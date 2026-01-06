package com.ron.inetpsa.model;


public record ProductData(ProductDetails product, InventoryStatus inventory, CustomerReview reviews) {
    @Override
    public String toString() {
        return product.name() + " | Available: " + inventory.available() +
                " | Rating: " + reviews.rating() + " (" + reviews.reviewCount() + " reviews)";
    }
}
