package controller;

import model.Model;
import model.TroikaCard;
import view.MyFrame;
import view.MyPanel;

public class Controller {
    Model model;
    MyPanel panel;

    public Controller() {
        // Создаем начальную карту с балансом 100 рублей
        model = new Model(new TroikaCard( 100.0));
        panel = new MyPanel(this);
        new MyFrame(panel);
    }

    public void tapCard() {
        model.tapCard();
    }

    public void addMoney(double amount) {
        model.addMoney(amount);
    }

    public TroikaCard getCurrentCard() {
        return model.getCurrentCard();
    }

    public static void main(String[] args) {
        new Controller();
    }
}