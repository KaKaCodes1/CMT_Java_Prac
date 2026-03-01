import java.util.Scanner;
public class Volume{
    public static void calcVolume(int l, int w, int h){
        System.out.println("The volume is: "+ l*w*h);
    }
    public static void main(String []args){
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the length:");
        int l = sc.nextInt();

        System.out.println("Enter the width:");
        int w = sc.nextInt();

        System.out.println("Enter the height:");
        int h = sc.nextInt();

        calcVolume(l, w, h);

        sc.close();
    }

}//end of class