import java.util.Scanner;
public class SwitchTest {
public static void main(String []args){
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter integer 5, 10 or 20:");
    int x = sc.nextInt();
    System.out.println("\n");
    
    switch(x){
        case 5:
        for(int i=1;i<=5;i++)
        System.out.println(i);
        break;

        case 10:
        int j = 1;
        while( j<=10){
            if(j%2==0){
                System.out.println(j);
                 }
            j++;
           
        }
        break;

        case 20:
        int k = 1;
        do{
            if(k%2==1){
                System.out.println(k);
            }
            k++;
        }
        while(k<=20);
        break;

        default:
        System.out.println("Not 5, 10 or 20");
    }
    sc.close();
}
}
