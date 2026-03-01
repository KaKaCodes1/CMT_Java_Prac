import java.util.Scanner;
class RectangularPrism{
    public static void main(String []args){
        Scanner param = new Scanner(System.in);

        System.out.println("Enter the length of the Rectangular Prism:");
        int x = param.nextInt();

        System.out.println("Enter the width of the Rectangular Prism:");
        int y = param.nextInt();

        System.out.println("Enter the height of the Rectangular Prism:");
        int z = param.nextInt();

        int SA = 2 * ((x*y) + (y*z) + (x*z));//Area of all the 6 faces of the Rectangular Prism
        int Vol = x * y * z;//length * width * height
        float Capacity = Vol / 1000; //converting to litres

        System.out.println("Length:\n" + x +" cm");
        System.out.println("Width:\n" + y +" cm");
        System.out.println("Height:\n" + z +" cm");

        System.out.println("Surface Area:\n" + SA +" squared centimeters");
        System.out.println("Volume:\n" + Vol +" cubic centimeters");
        System.out.println("Capacity:\n" + Capacity +" litres");

        param.close();

    }
}