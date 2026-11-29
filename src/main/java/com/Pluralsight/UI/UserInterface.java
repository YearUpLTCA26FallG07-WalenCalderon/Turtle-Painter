package com.Pluralsight.UI;

import com.Pluralsight.Shapes.Circle;
import com.Pluralsight.Shapes.Hexagon;
import com.Pluralsight.Shapes.Square;
import com.Pluralsight.Shapes.Triangle;
import com.Pluralsight.forms.Turtle;
import com.Pluralsight.forms.World;

import java.awt.Point;

public class UserInterface {

    public static void HomeScreen(World world, Turtle turtle) {
        System.out.printf("""
            _  _   __   _  _  ____    ____   ___  ____  ____  ____  __ _\s
                                / )( \\ /  \\ ( \\/ )(  __)  / ___) / __)(  _ \\(  __)(  __)(  ( \\
                                ) __ ((  O )/ \\/ \\ ) _)   \\___ \\( (__  )   / ) _)  ) _) /    /
                                \\_)(_/ \\__/ \\_)(_/(____)  (____/ \\___)(__\\_)(____)(____)\\_)__)           \s
            1) Add Shape
            2) SaveImage
            0) Exit
           \s""");

        int choice;
        int i = 0;
        do{
            choice = Console.promptForInt("Enter your choice");
            i++;
            switch (choice){
                case 0 -> {}
                case 1 -> shapeMenu(turtle);
                case 2 -> {
                    world.saveAs("World" + i + ".png");
                }//should I do this just in case?
                default -> System.out.println("Invalid choice try again! ");
            }
        }while(choice != 0);
    }


    public static void shapeMenu(Turtle turtle) {
        System.out.println("""
                 ____  _  _   __   ____  ____    _  _  ____  __ _  _  _      \s
                / ___)/ )( \\ / _\\ (  _ \\(  __)  ( \\/ )(  __)(  ( \\/ )( \\     \s
                \\___ \\) __ (/    \\ ) __/ ) _)   / \\/ \\ ) _) /    /) \\/ (     \s
                (____/\\_)(_/\\_/\\_/(__)  (____)  \\_)(_/(____)\\_)__)\\____/     \s""");

        int shape = Console.promptForInt(
                "Which shape? (1. Square, 2. Circle, 3. Triangle, 4. Hexagon): ");
        if (shape < 1 || shape > 4) {
            System.out.println("Invalid shape choice.");
            return;
        }

        int width = Console.promptForInt("Border width: ");
        String borderColor = Console.promptForString("Border color (e.g. #FF0000): ").trim();

        int x = Console.promptForInt("Enter x: ");
        int y = Console.promptForInt("Enter y: ");
        Point location = new Point(x, y);

        switch (shape) {
            case 1 -> {
                double sideLength = Console.promptForDouble("Side length: ");
                Square square = new Square(turtle, location, borderColor, width, sideLength);
                square.paint(null);
            }
            case 2 -> {
                double radius = Console.promptForDouble("Radius: ");
                Circle circle = new Circle(turtle, location, borderColor, width, radius);
                circle.paint(null);
            }
            case 3 -> {
                double sideLength = Console.promptForDouble("Side length: ");
                Triangle triangle = new Triangle(turtle, location, borderColor, width, sideLength);
                triangle.paint(null);
            }
            case 4 -> {
                double sideLength = Console.promptForDouble("Side length: ");
                Hexagon hexagon = new Hexagon(turtle, location, borderColor, width, sideLength);
                hexagon.paint(null);
            }
        }
    }
}
