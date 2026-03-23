package com.lld.pen.decorator;

import com.lld.pen.model.WritingInstrument;

public class GripDecorator implements WritingInstrument {

    private final WritingInstrument wrappedInstrument;

    public GripDecorator(WritingInstrument wrappedInstrument) {
        this.wrappedInstrument = wrappedInstrument;
    }

    @Override
    public void write(String text) {
        System.out.println("[Grip] Comfortable hold enabled.");
        wrappedInstrument.write(text);
    }
}
