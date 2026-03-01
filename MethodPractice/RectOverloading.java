
public class RectOverloading{
    //Methods that accept int
    public static int area(int x, int y){
        return x*y;
    }
    public static int perimeter(int x, int y){
        return (2*(x+y));
    }
    //Methods that accept double
    public static double area(double x, double y){
        return x*y;
    }
    public static double perimeter(double x, double y){
        return (2*(x+y));
    }
    public static void main(String []args){
        int l = 12;
        int w = 2;
        double dl=10.1;
        double dw=2.2;
        System.out.println("Area of an int rectangle"+area(l,w));
        System.out.println("Perimeter of an int rectangle"+perimeter(l,w));
        System.out.println("Area of an double rectangle"+area(dl,dw));
        System.out.println("Perimeter of an double rectangle"+perimeter(dl,dw));
    }
}