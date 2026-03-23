package com.lld.pen.strategy.writing;

public class GelWritingStrategy implements WritingStrategy {

    @Override
    public void write(String text) {
        System.out.println("[Gel] Writing with bold strokes: " + text);
    }
}
