package com.lld.pen.model;

import com.lld.pen.strategy.refill.RefillStrategy;
import com.lld.pen.strategy.startclose.StartCloseStrategy;
import com.lld.pen.strategy.writing.WritingStrategy;

public class Pen implements WritingInstrument {

    private final String type;
    private String inkColor;
    private boolean isOpen;

    private final WritingStrategy writingStrategy;
    private final RefillStrategy refillStrategy;
    private final StartCloseStrategy startCloseStrategy;

    public Pen(String type, String inkColor, WritingStrategy writingStrategy,
               RefillStrategy refillStrategy, StartCloseStrategy startCloseStrategy) {
        this.type = type;
        this.inkColor = inkColor;
        this.writingStrategy = writingStrategy;
        this.refillStrategy = refillStrategy;
        this.startCloseStrategy = startCloseStrategy;
        this.isOpen = false;
    }

    @Override
    public void write(String text) {
        if (!isOpen) {
            System.out.println("Pen is closed! Please start the pen first.");
            return;
        }
        System.out.println("Using " + inkColor + " ink:");
        writingStrategy.write(text);
    }

    public void refill(String color) {
        this.inkColor = color;
        refillStrategy.refill(color);
    }

    public void start() {
        startCloseStrategy.start();
        this.isOpen = true;
    }

    public void close() {
        startCloseStrategy.close();
        this.isOpen = false;
    }

    public String getType() {
        return type;
    }

    public String getInkColor() {
        return inkColor;
    }

    public boolean isOpen() {
        return isOpen;
    }
}
