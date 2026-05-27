package com.example.caffe;

import java.util.ArrayList;

public class order {

    private ArrayList<Coffe> items = new ArrayList<>();

    public void addCoffee(Coffe coffee) {
        items.add(coffee);
    }

    public double getTotal() {
        double total = 0;

        for (Coffe coffee : items) {
            total += coffee.getPrice();
        }

        return total;
    }

    public ArrayList<Coffe> getItems() {
        return items;
    }

    public void clear() {
        items.clear();
    }
}

