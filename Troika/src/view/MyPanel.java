package view;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Font;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import controller.Controller;
import model.TroikaCard;
import model.ColorScheme;

public class MyPanel extends JPanel {
    private final Controller controller;
    private JLabel balanceLabel;
    private JLabel statusLabel;
    private JButton tapButton;
    private JButton addMoneyButton;

    public MyPanel(Controller controller) {
        this.controller = controller;
        setBackground(ColorScheme.BACKGROUND.getColor());
        setLayout(new BorderLayout());

        initComponents();
        setupLayout();
    }

    private void initComponents() {
        // Создаем компоненты
        balanceLabel = new JLabel("Баланс: ");
        statusLabel = new JLabel("Статус: ");

        tapButton = new JButton("Приложить карту (-50 руб)");
        addMoneyButton = new JButton("Пополнить карту (+50 руб)");

        // Настраиваем шрифты
//        Font boldFont = new Font("Arial", Font.BOLD, 16);
//        balanceLabel.setFont(boldFont);
//        statusLabel.setFont(boldFont);
//
//        Font buttonFont = new Font("Arial", Font.PLAIN, 14);
//        tapButton.setFont(buttonFont);
//        addMoneyButton.setFont(buttonFont);

        // Добавляем обработчики кнопок
        tapButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.tapCard();
                updateCardInfo();
                repaint();
            }
        });

        addMoneyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.addMoney(50);
                updateCardInfo();
                repaint();
            }
        });
    }

    private void setupLayout() {
        // Верхняя панель с информацией о карте
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        infoPanel.setBackground(ColorScheme.PANEL_BACKGROUND.getColor());
        infoPanel.add(balanceLabel);
        infoPanel.add(statusLabel);

        // Панель с кнопками
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.add(tapButton);
        buttonPanel.add(addMoneyButton);

        // Добавляем все на основную панель
        add(infoPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);

        // Обновляем информацию при создании
        updateCardInfo();
    }

    public void updateCardInfo() {
        TroikaCard card = controller.getCurrentCard();
        if (card != null) {
            balanceLabel.setText("Баланс: " + card.getBalance() + " руб");

            String statusText = "Статус: " + card.getState().getDescription();
            statusLabel.setText(statusText);

            // Меняем цвет статуса на цвета из enum
            if (card.getState() == model.CardState.HAS_MONEY) {
                statusLabel.setForeground(ColorScheme.MONEY_GREEN.getColor());
            } else {
                statusLabel.setForeground(ColorScheme.NO_MONEY_RED.getColor());
            }

            // Блокируем кнопку при недостатке средств
            tapButton.setEnabled(card.getBalance() >= 50);
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Дополнительная информация в центре
        g2.setColor(ColorScheme.TEXT_COLOR.getColor());
        g2.setFont(new Font("Arial", Font.PLAIN, 14));
        g2.drawString("Карта 'Тройка'", 50, 100);
        g2.setFont(new Font("Arial", Font.PLAIN, 12));
        g2.drawString("Стоимость одной поездки: 50 рублей", 50, 150);

        // Информация о состоянии с цветами из enum
        TroikaCard card = controller.getCurrentCard();
        if (card != null) {
            if (card.getState() == model.CardState.HAS_MONEY) {
                g2.setColor(ColorScheme.MONEY_GREEN.getColor());
                g2.drawString("Готово к поездке", 50, 180);
            } else {
                g2.setColor(ColorScheme.NO_MONEY_RED.getColor());
                g2.drawString("Недостаточно средств", 50, 180);
            }
        }
    }
}