package com.lld.pen.strategy.refill;

public class StandardRefillStrategy implements RefillStrategy {

    @Override
    public void refill(String color) {
        System.out.println("Replacing refill cartridge with color: " + color);
    }
}
