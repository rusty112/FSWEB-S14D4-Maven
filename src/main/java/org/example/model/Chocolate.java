package org.example.model;

public class Chocolate extends ProductForSale {
    private int cocoaRate;

    public Chocolate(String type, double price, String description) {
        this(type, price, description, 70);
    }

    public Chocolate(String type, double price, String description, int cocoaRate) {
        super(type, price, description);
        this.cocoaRate = cocoaRate;
    }

    public int getCocoaRate() {
        return cocoaRate;
    }

    @Override
    public void showDetails() {
        System.out.println("Chocolate -> Tip: " + getType() + ", Fiyat: " + getPrice()
                + ", Açıklama: " + getDescription() + ", Kakao oranı: " + cocoaRate);
    }
}
