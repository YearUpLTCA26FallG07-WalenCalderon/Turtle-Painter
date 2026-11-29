package com.Pluralsight.Shapes;

import com.Pluralsight.forms.Turtle;

import java.awt.*;

public class Triangle extends Shape {

    private final double sideLength;

    public Triangle(Turtle turtle, Point location, String color, int width, double sideLength) {
        super(turtle, location, color, width);
        this.sideLength = sideLength;

    }

    @Override
    public void drawOutlines(){
        Turtle turtle = getTurtle();

        for (int side = 0; side < 3; side++) {
            turtle.forward(sideLength);
            turtle.turnRight( 360.0 / 3);
        }
    }

    public void shape(){
        drawOutlines();
    }



}
