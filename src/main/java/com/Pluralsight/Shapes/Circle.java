package com.Pluralsight.Shapes;

import com.Pluralsight.forms.Turtle;

import java.awt.*;

public class Circle extends Shape {
    private final double step;

    public Circle(Turtle turtle, Point location, String color, int width, double radius) {
        super(turtle, location, color, width);
        this.step = 2 * Math.PI * radius / 360;
    }

    @Override
    public void drawOutlines(){
        Turtle turtle = getTurtle();
        turtle.setDelay(0.005);
        for (int i = 0; i < 360; i++)  {
            turtle.forward(step);
            turtle.turnRight(1);
        }
    }
    public void shape(){
        drawOutlines();
    }

}
