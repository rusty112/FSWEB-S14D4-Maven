package org.example.model;

public class Bread extends ProductForSale {
    private String flourType;

    public Bread(String type, double price, String description) {
        this(type, price, description, "Beyaz un");
    }

    public Bread(String type, double price, String description, String flourType) {
        super(type, price, description);
        this.flourType = flourType;
    }

    public String getFlourType() {
        return flourType;
    }

    @Override
    public void showDetails() {
        System.out.println("Bread -> Tip: " + getType() + ", Fiyat: " + getPrice()
                + ", Açıklama: " + getDescription() + ", Un çeşidi: " + flourType);
    }
}
