package com.lld.pen;

import com.lld.pen.decorator.GripDecorator;
import com.lld.pen.model.Pen;
import com.lld.pen.model.Pencil;
import com.lld.pen.model.WritingInstrument;
import com.lld.pen.strategy.refill.InkBottleRefillStrategy;
import com.lld.pen.strategy.refill.StandardRefillStrategy;
import com.lld.pen.strategy.startclose.CapStrategy;
import com.lld.pen.strategy.startclose.ClickStrategy;
import com.lld.pen.strategy.writing.BallPointWritingStrategy;
import com.lld.pen.strategy.writing.GelWritingStrategy;
import com.lld.pen.strategy.writing.InkWritingStrategy;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== BallPoint Pen (Click) ===");
        Pen ballPointPen = new Pen("BallPoint", "Blue",
                new BallPointWritingStrategy(),
                new StandardRefillStrategy(),
                new ClickStrategy());

        ballPointPen.write("Hello");
        ballPointPen.start();
        ballPointPen.write("Hello World");
        ballPointPen.refill("Red");
        ballPointPen.write("Red text");
        ballPointPen.close();

        System.out.println("\n=== Gel Pen (Cap) ===");
        Pen gelPen = new Pen("Gel", "Black",
                new GelWritingStrategy(),
                new StandardRefillStrategy(),
                new CapStrategy());

        gelPen.start();
        gelPen.write("Gel writing");
        gelPen.close();

        System.out.println("\n=== Ink Pen (Cap) ===");
        Pen inkPen = new Pen("Ink", "Black",
                new InkWritingStrategy(),
                new InkBottleRefillStrategy(),
                new CapStrategy());

        inkPen.start();
        inkPen.write("Ink writing");
        inkPen.refill("Blue");
        inkPen.close();

        System.out.println("\n=== Pencil ===");
        Pencil pencil = new Pencil("HB");
        pencil.write("Pencil writing");

        System.out.println("\n=== BallPoint Pen with Grip ===");
        Pen penForGrip = new Pen("BallPoint", "Blue",
                new BallPointWritingStrategy(),
                new StandardRefillStrategy(),
                new ClickStrategy());
        penForGrip.start();

        WritingInstrument grippedPen = new GripDecorator(penForGrip);
        grippedPen.write("Writing with grip");

        System.out.println("\n=== Pencil with Grip ===");
        WritingInstrument grippedPencil = new GripDecorator(new Pencil("2B"));
        grippedPencil.write("Pencil with grip");
    }
}
