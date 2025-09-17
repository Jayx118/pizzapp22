package com.example.pizzaapp.models;

/* loaded from: classes3.dex */
public class CartItem {
    private String crust;
    private String id;
    private String pizzaId;
    private String pizzaName;
    private double price;
    private int quantity;
    private String size;
    private String toppings;

    public CartItem() {
    }

    public CartItem(String id, String pizzaId, String pizzaName, int quantity, double price, String size, String crust, String toppings) {
        this.id = id;
        this.pizzaId = pizzaId;
        this.pizzaName = pizzaName;
        this.quantity = quantity;
        this.price = price;
        this.size = size;
        this.crust = crust;
        this.toppings = toppings;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPizzaId() {
        return this.pizzaId;
    }

    public void setPizzaId(String pizzaId) {
        this.pizzaId = pizzaId;
    }

    public String getPizzaName() {
        return this.pizzaName;
    }

    public void setPizzaName(String pizzaName) {
        this.pizzaName = pizzaName;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getSize() {
        return this.size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getCrust() {
        return this.crust;
    }

    public void setCrust(String crust) {
        this.crust = crust;
    }

    public String getToppings() {
        return this.toppings;
    }

    public void setToppings(String toppings) {
        this.toppings = toppings;
    }
}