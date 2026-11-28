package com.Pluralsight.Shapes;

import com.Pluralsight.forms.Turtle;

import java.awt.*;

public class Triangle extends Shape {

    private double sideLength;
    private double angle;

    public Triangle(Turtle turtle, Point location, String color, int width, double angle,  double sideLength) {
        super(turtle, location, color, width);
        this.angle =  angle;
        this.sideLength = sideLength;

    }

    public void drawSides(){
        Turtle turtle = getTurtle();

        for (int side = 0; side < 4; side++) {
            turtle.forward(sideLength);
            turtle.turnRight(90);
        }
    }

    public void shape(){
        drawSides();
    }

    @Override
    public void paint(Graphics g) {
        Turtle turtle = getTurtle();
        Color color = Color.decode(getColor());

        turtle.penUp();
        turtle.goTo(getLocation());
        turtle.setHeading(0);
        turtle.setColor(color);
        turtle.setPenWidth(getWidth());
        turtle.penDown();

        drawSides();
    }
}
