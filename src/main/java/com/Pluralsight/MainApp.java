package com.Pluralsight;

import com.Pluralsight.forms.Turtle;
import com.Pluralsight.forms.World;

import static com.Pluralsight.UI.UserInterface.HomeScreen;

public class MainApp
{
    public static void main(String[] args)
    {
        World world = new World(1000, 1000);
        Turtle turtle = new Turtle(world);
        HomeScreen(world, turtle);
    }
}
