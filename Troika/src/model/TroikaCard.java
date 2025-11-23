package model;
public class TroikaCard {
    private double balance;
    private CardState state;

    public TroikaCard(double balance) {
        this.balance = balance;
        updateState();
        System.out.println("Создана карта:  с балансом: " + balance);
    }

    public void tapCard() {
        if (state == CardState.HAS_MONEY && balance >= 50) {
            balance -= 50;
            System.out.println("Оплачен проезд. Списано 50 рублей. Остаток: " + balance);
        } else {
            System.out.println("Недостаточно средств для проезда! Баланс: " + balance);
        }
        updateState();
    }

    public void addMoney(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Карта пополнена на " + amount + " рублей. Новый баланс: " + balance);
        }
        updateState();
    }

    private void updateState() {
        if (balance >= 50) {
            state = CardState.HAS_MONEY;
        } else {
            state = CardState.NO_MONEY;
        }
        System.out.println("Состояние карты: " + state.getDescription());
    }

    // Геттеры

    public double getBalance() {
        return balance;
    }

    public CardState getState() {
        return state;
    }
}