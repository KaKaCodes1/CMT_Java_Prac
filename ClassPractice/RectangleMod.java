/*
import java.util.Scanner;
public class RectangleMod{
    Scanner inpt= new Scanner(System.in);
    int width;
    int length;

    RectangleMod(){
        setLength();
        setWidth();
    }        


    public static void setLength(){
        System.out.println("Enter length:");
        this.length=inpt.nextInt();
    }
    public static void setWidth(){
        
    }
    public static int getLength(int length){
        return length;
    }
    public static int getWidth(int width){
        return width;
    }
}
*/
import java.util.Scanner;

public class RectangleMod {
    Scanner input = new Scanner(System.in);
    int width;
    int length;

    RectangleMod() {
        setLength();
        setWidth();
    }

    public void setLength() {
        System.out.println("Enter length:");
        this.length = input.nextInt();
    }

    public void setWidth() {
        System.out.println("Enter width:");
        this.width = input.nextInt();
    }

    public int getLength() {
        return this.length;
    }

    public int getWidth() {
        return this.width;
    }

    public int calculatePerimeter() {
        return 2 * (this.length + this.width);
    }

    public static void main(String[] args) {
        RectangleMod rect = new RectangleMod();
        int perimeter = rect.calculatePerimeter();
        System.out.println("Width is: "+rect.getWidth());
        System.out.println("Length is: "+rect.getLength());
        System.out.println("Perimeter of the rectangle is: " + perimeter);
    }
}
