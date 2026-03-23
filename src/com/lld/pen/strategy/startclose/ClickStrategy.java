package com.lld.pen.strategy.startclose;

public class ClickStrategy implements StartCloseStrategy {

    @Override
    public void start() {
        System.out.println("Clicking pen to extend nib...");
    }

    @Override
    public void close() {
        System.out.println("Clicking pen to retract nib...");
    }
}
