import java.util.Scanner;
class ArithmeticExercise{
    public static void main(String []args){
        Scanner scr = new Scanner (System.in);

        //area of rectangle
        System.out.println("\nCalculate area of a rectangle\n");

        System.out.println("Enter length");
        int l = scr.nextInt();

        System.out.println("Enter width");
        int w = scr.nextInt();

        int a = l*w;
        System.out.println("The area of the rectangle is " + a);

        //area of triangle
        System.out.println("\nCalculate the area of triangle.\n");

        System.out.println("Enter base");
        int b = scr.nextInt();

        System.out.println("Enter height");
        int h = scr.nextInt();

        double area = 0.5*b*h;
        System.out.println("The area of the triangle is "+ area);

        // calculate the area of circle.
        System.out.println("\nCalculate the area of circle.\n");

        System.out.println("Enter Radius");
        int r = scr.nextInt();

        double areaC = (3.14)*(Math.pow(r,2));
        System.out.println("The area of the circle is " + areaC);

        scr.close();


        
    }
}