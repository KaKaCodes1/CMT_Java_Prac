import java.util.Scanner;
public class TwoIntegers {
public static void main(String []args){
    Scanner sc = new Scanner (System.in);

    System.out.println("Enter value of X");
    int x = sc.nextInt();

    System.out.println("Enter value of Y");
    int y = sc.nextInt();

    int sum =0;
    for (int count=Math.min(x,y);count<=Math.max(x,y);count++){
        sum+=count;
    }
    System.out.println("Your sum of numbers between "+x+" and "+y+" is: "+sum);

    sc.close();
    
}
}
