import java.util.*;
abstract class Shape2D {
abstract double calculateArea();
abstract double calculatePerimeter();
}
// Square
class Square extends Shape2D {
 double length;
public Square(double length) {
this.length = length;
}
// Override
double calculateArea() {
return length * length;
}
// Override
double calculatePerimeter() {
return 4 * length;
}
public void getS
}
// Rectangle
class Rectangle extends Shape2D {
private double length;
private double width;
public Rectangle(double length, double width) {
this.length = length;
this.width = width;
}
// Override
double calculateArea() {
return length * width;
}
// Override
double calculatePerimeter() {
return 2 * (length + width);
}
}
// Triangle
class Triangle extends Shape2D {
private double base;
private double height;
private double hypotenuse;
public Triangle(double base, double height, double hypotenuse) {
this.base = base;
this.height = height;
this.hypotenuse = hypotenuse;
}
// Override
double calculateArea() {
return (base * height) / 2;
}
// Override
double calculatePerimeter() {
return base + height + hypotenuse;
}
}
// Circle
class Circle extends Shape2D {
private double radius;
public Circle(double radius) {
this.radius = radius;
}
// Override
double calculateArea() {
return Math.PI * radius * radius;
}
// Override
double calculatePerimeter() {
return 2 * Math.PI * radius;
}
}


public class Shapes {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
while(true){
    int choice;
    System.out.println("[1]Calculate perimeter and area of a Square");
    System.out.println("[2]Calculate perimeter and area of a Rectangle");
    System.out.println("[3]Calculate perimeter and area of a Triangle");
    System.out.println("[4]Calculate perimeter and area of a Circle");
    System.out.println("[5]Exit");
    System.out.println();
    System.out.println("Enter number to continue");
    
    choice=scanner.nextInt();
    switch(choice){
        case 1:
        // Square
        System.out.println("Enter the length of the square:");
        double squareLength = scanner.nextDouble();
        Square square = new Square(squareLength);

        // Print results
        System.out.println("Square:");
        System.out.println("Area: " + square.calculateArea());
        System.out.println("Perimeter: " + square.calculatePerimeter());
        System.out.println();
        break;

        case 2:
        // Rectangle
        System.out.println("Enter the length of the rectangle:");
        double rectangleLength = scanner.nextDouble();
        System.out.println("Enter the width of the rectangle:");
        double rectangleWidth = scanner.nextDouble();
        Rectangle rectangle = new Rectangle(rectangleLength, rectangleWidth);

        // Print results
        System.out.println("Rectangle:");
        System.out.println("Area: " + rectangle.calculateArea());
        System.out.println("Perimeter: " + rectangle.calculatePerimeter());
        System.out.println();
        break;

        case 3:
        // Triangle
        System.out.println("Enter the base of the triangle:");
        double trianglebase = scanner.nextDouble();
        System.out.println("Enter the height of the triangle:");
        double triangleheight = scanner.nextDouble();
        System.out.println("Enter the hypotenuse of the triangle:");
        double trianglehypotenuse = scanner.nextDouble();
        Triangle triangle = new Triangle(trianglebase, triangleheight, trianglehypotenuse);

        // Print results
        System.out.println("Triangle:");
        System.out.println("Area: " + triangle.calculateArea());
        System.out.println("Perimeter: " + triangle.calculatePerimeter());
        System.out.println();

        break;

        case 4:
        // Circle
        System.out.println("Enter the radius of the circle:");
        double circleRadius = scanner.nextDouble();
        Circle circle = new Circle(circleRadius);
        
        // Print results
        System.out.println("Circle:");
        System.out.println("Area: " + circle.calculateArea());
        System.out.println("Perimeter: " + circle.calculatePerimeter());
        break;

        case 5:
        System.out.println("You are exiting the menu!");
        System.exit(0);
        break;

        default:
        System.out.println("Invalid Option");
        break;

        
    }//end of switch
    scanner.close(); // Close the scanner
} //end of loop   


}//end of main
}//end of class
