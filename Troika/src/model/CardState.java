package model;

public enum CardState {
    HAS_MONEY("Деньги есть"),
    NO_MONEY("Нет денег");
    private final String description;
    CardState(String description) {
        this.description = description;
    }
    public String getDescription() {
        return description;
    }
}