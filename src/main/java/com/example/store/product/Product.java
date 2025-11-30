package com.example.store.product;

public record Product(
        Long id,
        String title,
        Double price,
        String description,
        String category,
        String image,
        Rating rating
) {
    public record Rating(double rate, int count) {}
}
