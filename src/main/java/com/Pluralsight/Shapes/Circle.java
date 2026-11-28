package com.Pluralsight.Shapes;

import com.Pluralsight.forms.Turtle;

import java.awt.*;

public class Circle extends Shape {
    private double radius;
    private double step ;

    public Circle(Turtle turtle, Point location, String color, int width,double radius, double step) {
        super(turtle, location, color, width);
        this.radius = radius;
        this.step = 2 * Math.PI * radius/ 360;
    }

    public void drawSides(){
        Turtle turtle = getTurtle();
        turtle.setDelay(0.005);
        for (int i = 0; i < 360; i++)  {
            turtle.forward(step);
            turtle.turnRight(1);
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
