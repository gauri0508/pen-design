package com.lld.pen.strategy.writing;

public class BallPointWritingStrategy implements WritingStrategy {

    @Override
    public void write(String text) {
        System.out.println("[BallPoint] Writing smoothly: " + text);
    }
}
