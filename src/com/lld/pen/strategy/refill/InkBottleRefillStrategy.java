package com.lld.pen.strategy.refill;

public class InkBottleRefillStrategy implements RefillStrategy {

    @Override
    public void refill(String color) {
        System.out.println("Dipping nib into ink bottle with color: " + color);
    }
}
