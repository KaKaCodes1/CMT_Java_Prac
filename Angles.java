import java.util.Scanner;
class Angles{
    public static void main(String []args){
        Scanner Degree = new Scanner(System.in);

        System.out.println("Enter value of the obtuse angle X (must be larger than 90 degrees):");
        int X = Degree.nextInt();

        System.out.println("Enter value of the acute angle Y (must be smaller than 90 degrees):");
        int Y = Degree.nextInt();

        int Z = 180 - X;//angles on a straight line add up to 180
        int S = 180 - (X + Y); //angles in a triangle add up to 180

        System.out.println("Value of x:\n"+X);
        System.out.println("Value of y:\n"+Y);
        System.out.println("Value of z:\n"+Z);
        System.out.println("Value of s:\n"+S);

        Degree.close();
    }
}