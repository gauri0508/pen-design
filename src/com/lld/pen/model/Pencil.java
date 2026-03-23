package com.lld.pen.model;

public class Pencil implements WritingInstrument {

    private final String hardness;

    public Pencil(String hardness) {
        this.hardness = hardness;
    }

    @Override
    public void write(String text) {
        System.out.println("[Pencil " + hardness + "] Writing: " + text);
    }

    public String getHardness() {
        return hardness;
    }
}
