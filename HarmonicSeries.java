import java.util.Scanner;
public class HarmonicSeries {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n= 1;
        
            System.out.print("Enter a positive integer (0 to exit): ");
            n = sc.nextInt();
          

        double sum=0.0;
        for(int i=1; i<=n; i++){
            sum += 1.0 / (i * i);
        }

         // Display the sum
        System.out.println("The sum of the series is: " + sum);
    }
}
