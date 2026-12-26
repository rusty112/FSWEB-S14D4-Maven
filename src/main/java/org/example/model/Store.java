package org.example.model;

public class Store {
    public static void main(String[] args) {
        ProductForSale[] products = {
                new Chocolate("Bitter", 45, "Bitter çikolata", 80),
                new Coke("Zero", 35, "330 ml kutu", true),
                new Bread("Tam buğday", 15, "Taş fırın ekmeği", "Tam buğday unu")
        };
        listProducts(products);
    }

    public static void listProducts(ProductForSale[] products) {
        for (ProductForSale product : products) {
            product.showDetails();
        }
    }
}
