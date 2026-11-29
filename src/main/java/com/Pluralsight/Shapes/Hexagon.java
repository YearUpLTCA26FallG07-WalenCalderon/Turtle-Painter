package com.Pluralsight.Shapes;

import com.Pluralsight.forms.Turtle;

import java.awt.*;

public class Hexagon extends Shape {

    private double sideLength;
    private double angle;

    public Hexagon(Turtle turtle, Point location, String color, int width, double angle,  double sideLength) {
        super(turtle, location, color, width);
        this.angle =  angle;
        this.sideLength = sideLength;
    }

    @Override
    public void drawOutlines(){
        Turtle turtle = getTurtle();

        for (int side = 0; side < 6; side++) {
            turtle.forward(sideLength);
            turtle.turnRight( 360.0 / 6);
        }
    }

    public void shape(){
        drawOutlines();
    }
}
