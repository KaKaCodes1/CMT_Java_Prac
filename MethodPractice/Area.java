public class Area {
    //Area of rectangle
    public static double area(double l,double w){
        return l*w;
    }
    //Area of Square
    public static double area(double s){
        return s*s;
    }
    //Area of triangle
    public static double area(double B,double h, String Shape){
        if(Shape=="Triangle"){
        return 0.5*(B*h);
        }
        else{
            System.out.println("Invalid shape");
            return 0;
        }
    }

    public static double area(double r, boolean isCircle){
        if(isCircle==true){
        return (double)(Math.PI*r*r);
    }
        else{
            System.out.println("Invalid shape");
            return 0;
        }
    }
    public static void main(String []args){
        double l = 10.00;
        double w = 2.00;
        double s = 4.00;
        double B = 30.00;
        double h = 6.00;
        double r = 7.00;

        System.out.println("Area of rectangle: "+area(l,w));
        System.out.println("Area of square: "+area(s));
        System.out.println("Area of triangle: "+area(B,h,"Tri"));
        System.out.println("Area of circle: "+area(r,true));

        
    }
}
