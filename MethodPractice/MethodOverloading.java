public class MethodOverloading {
    public static int min(int x, int y){
        
        if(x<y){
            return x;
        }
        else {
            return y;
        }
    }
    public static double min(double x, double y){
        
        if(x<y){
            return x;
        }
        else{
            return y;
        }
    }
    public static void main(String []args){
        int h=23;
        int g=21;
        double j=0.88;
        double k=1.234;
        int result1=min(h,g);
        double result2=min(j,k);
        System.out.println("min value= "+result1);
        System.out.println("min value= "+result2);
    }
}
