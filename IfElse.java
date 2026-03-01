import java.util.Scanner;

class IfElse{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter x");
        int x = sc.nextInt();
        if(x>1 && x<67){
        if(x%2==1){
            System.out.println("x is "+x);
        }
        }
        else{System.out.println("x does not satisfy");}
        sc.close();
    }
}