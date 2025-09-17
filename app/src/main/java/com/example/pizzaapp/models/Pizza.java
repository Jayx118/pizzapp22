package com.example.pizzaapp.models;

import java.util.List;

/* loaded from: classes3.dex */
public class Pizza {
    private String category;
    private String description;
    private String id;
    private String imageUrl;
    private List<String> ingredients;
    private String name;
    private double price;
    private List<String> sizes;

    public Pizza(String pizzaId, String margheritaPizza, String s, double v, String url, String vegetarian, boolean b) {
    }

    public Pizza(String id, String name, String description, double price, String category, List<String> ingredients, List<String> sizes, String imageUrl) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.ingredients = ingredients;
        this.sizes = sizes;
        this.imageUrl = imageUrl;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return this.category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public List<String> getIngredients() {
        return this.ingredients;
    }

    public void setIngredients(List<String> ingredients) {
        this.ingredients = ingredients;
    }

    public List<String> getSizes() {
        return this.sizes;
    }

    public void setSizes(List<String> sizes) {
        this.sizes = sizes;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}