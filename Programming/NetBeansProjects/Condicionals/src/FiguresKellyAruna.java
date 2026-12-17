
import java.io.PrintStream;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author kellyaruna
 */
public class FiguresKellyAruna {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }
// Constante PI definida manualmente, como pide el enunciado
    public static final double PI = 3.1416;

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("""
        === MAIN MENU ===
        1. Square
        2. Rectangle
        3. Circle
        4. Regular polygon
        5. Triangle

        Choose an option:
         """);
        int option = s.nextInt();
        s.nextLine();

        switch (option) {
            case 1 -> {
                System.out.println("""
                 =====SQUARE=====
                                   """);
                System.out.println("Enter the side of the square:");
                double squareSide = s.nextDouble();
                s.nextLine();
                double squareArea = squareSide * squareSide;
                String squareMessage = (squareSide >= 0) ? "The area of the square is: " + squareArea : "The measure is not valid.";
                System.out.println(squareMessage);
            }
            case 2 -> {
                System.out.println("""
                 =====RECTANGLE=====
                                   """);
                System.out.println("Enter the base of the rectangle:");
                double rectangleBase = s.nextDouble();
                s.nextLine();
                System.out.println("Enter the height of the rectangle:");
                double rectangleHeight = s.nextDouble();
                s.nextLine();
                double rectangleArea = rectangleBase * rectangleHeight;
                String rectangleMessage = (rectangleBase >= 0 && rectangleHeight >= 0) ? "The area of the rectangle is: " + rectangleArea : "The measures are not valid.";
                System.out.println(rectangleMessage);
            }
            case 3 -> {
                System.out.println("""
                 =====CIRCLE=====
                                   """);
                System.out.println("Enter the radius of the circle:");
                double circleRadius = s.nextDouble();
                s.nextLine();
                double circleArea = PI * (circleRadius * circleRadius);
                String circleMessage = (circleRadius >= 0) ? "The area of the circle is: " + circleArea : "The measure is not valid.";
                System.out.println(circleMessage);
            }
            case 4 -> {
                System.out.println("""
                 =====REGULAR POLYGON=====
                                   """);
                System.out.println("Enter the number of sides of the polygon:");
                int numberOfSides = s.nextInt();
                s.nextLine();
                System.out.println("Enter the side length of the polygon:");
                double sideLength = s.nextDouble();
                s.nextLine();
                System.out.println("Enter the apothem of the polygon:");
                double apothem = s.nextDouble();
                s.nextLine();
                double polygonArea = (numberOfSides * sideLength * apothem) / 2;
                String polygonMessage = (numberOfSides >= 0 && sideLength >= 0 && apothem >= 0) ? "The area of the regular polygon is: " + polygonArea : "The measures are not valid.";
                System.out.println(polygonMessage);
            }
            case 5 -> {
                System.out.println("""
                 =====TRIANGLE=====
                                   """);
                System.out.println("Enter the base of the triangle:");
                double triangleBase = s.nextDouble();
                s.nextLine();
                System.out.println("Enter the height of the triangle:");
                double triangleHeight = s.nextDouble();
                s.nextLine();
                double triangleArea = (triangleBase * triangleHeight) / 2;
                String triangleMessage = (triangleBase >= 0 && triangleHeight >= 0) ? "The area of the triangle is: " + triangleArea : "The measures are not valid.";
                System.out.println(triangleMessage);

                System.out.println("Now enter the length of the three sides:");
                System.out.print("Side 1: ");
                double side1 = s.nextDouble();
                s.nextLine();
                System.out.print("Side 2: ");
                double side2 = s.nextDouble();
                s.nextLine();
                System.out.print("Side 3: ");
                double side3 = s.nextDouble();
                s.nextLine();
                if (side1 < side2 + side3 && side2 < side1 + side3 && side3 < side1 + side2) {
                    System.out.println("A valid triangle can be formed.");
                    if (side1 == side2 && side2 == side3) {
                        System.out.println("It is an equilateral triangle.");
                    } else if (side1 == side2 || side1 == side3 || side2 == side3) {
                        System.out.println("It is an isosceles triangle.");
                    } else {
                        System.out.println("It is a scalene triangle.");
                    }
                } else {
                    System.out.println("A valid triangle cannot be formed.");
                }
            }
            default -> {
                System.out.println("That is not a valid option.");
            }
        }
    }

}
   