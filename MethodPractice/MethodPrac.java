//Method to find the maximum integer between 2 integers
// public class MethodPrac {
// public static int max(int n1, int n2){
//     return Math.max(n1,n2);
// }
// public static void main(String []args){
//     int x=2;
//     int y=3;
//     System.out.println("max is: "+max(2,3));
// }
// }

//Method to find sum of 3 numbers
// public class MethodPrac{
//     public static int findSum(int x, int y, int z){
//         return x+y+z;
//     }
//     public static void main(String []args){
//        int sum=findSum(8, 4, 4);
//        System.out.print("Sum is: "+sum); 
//     }
// }

//Method  that receives two integer values x and y and return the power of the two
import java.util.Scanner;
public class MethodPrac{
    
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of x");
        int a=sc.nextInt();
        System.out.println("Enter value of y");
        int b=sc.nextInt();
        System.out.println("Power of x to y\n"+powers(a, b));
        sc.close();
    }
    public static int powers(int x, int y){
        return (int)(Math.pow(x,y));
    }
}
// //Method that doesn't require return (void)
// public class MethodPrac{
//     public static void pointTest(double point){
//         if(point>=9.99){
//             System.out.println("Expensive stuff");
//         }
//         else{
//             System.out.println("Cheap stuff");
//         }
//     }
//     public static void main(String []args){
//         pointTest(2.35);
//     }
// }
