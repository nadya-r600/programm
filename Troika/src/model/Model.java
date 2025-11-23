package model;

public class Model {
    private TroikaCard currentCard;
//
    public Model(TroikaCard card) {
        this.currentCard = card;
    }
//
    public TroikaCard getCurrentCard() {
        return currentCard;
    }
//
    public void tapCard() {
        if (currentCard != null) {
            currentCard.tapCard();
        }
    }

    public void addMoney(double amount) {
        if (currentCard != null) {
            currentCard.addMoney(amount);
        }
    }
}