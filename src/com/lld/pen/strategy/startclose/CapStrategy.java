package com.lld.pen.strategy.startclose;

public class CapStrategy implements StartCloseStrategy {

    @Override
    public void start() {
        System.out.println("Removing cap...");
    }

    @Override
    public void close() {
        System.out.println("Putting cap back on...");
    }
}
