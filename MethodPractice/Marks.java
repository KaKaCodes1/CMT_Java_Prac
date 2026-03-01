import java.util.Scanner;
public class Marks{
    public static int total(int x, int y){
        return x+y;
    }
    public static void comment(int z){
        if(z>=50){
            System.out.println("Excellent! You passed!!");
        }
        else{
            System.out.println("You failed!!");
        }
    }
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter CAT marks:");
        int cat = sc.nextInt();

        System.out.println("Enter EXAM marks:");
        int exam = sc.nextInt();

        int totalMarks= total(cat, exam);
        comment(totalMarks);

        sc.close();
    }
}