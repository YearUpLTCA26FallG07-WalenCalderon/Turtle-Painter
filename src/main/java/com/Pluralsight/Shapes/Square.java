package com.Pluralsight.Shapes;

import com.Pluralsight.forms.Turtle;

import java.awt.*;

public class Square extends Shape {
    private double sideLength;

    public Square(Turtle turtle, Point location, String color, int width,double sideLength) {
        super(turtle, location, color, width);
        this.sideLength = sideLength;
    }

    @Override
    public void drawOutlines(){
        Turtle turtle = getTurtle();

        for (int side = 0; side < 4; side++) {
            turtle.forward(sideLength);
            turtle.turnRight(90);
        }
    }

    public void shape(){
        drawOutlines();
    }

}
