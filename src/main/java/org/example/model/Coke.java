package org.example.model;

public class Coke extends ProductForSale {
    private boolean sugarFree;

    public Coke(String type, double price, String description) {
        this(type, price, description, false);
    }

    public Coke(String type, double price, String description, boolean sugarFree) {
        super(type, price, description);
        this.sugarFree = sugarFree;
    }

    public boolean isSugarFree() {
        return sugarFree;
    }

    @Override
    public void showDetails() {
        System.out.println("Coke -> Tip: " + getType() + ", Fiyat: " + getPrice()
                + ", Açıklama: " + getDescription() + ", Şekersiz: " + sugarFree);
    }
}
