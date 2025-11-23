package view;

import javax.swing.JFrame;

public class MyFrame extends JFrame {

    public MyFrame(MyPanel panel) {
        setTitle("Карта Тройка");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(450, 400);
        setLocationRelativeTo(null);
        setVisible(true);
        add(panel);
    }
}