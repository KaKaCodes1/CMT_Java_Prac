import java.util.Scanner;
class MVD{
    public static void main(String []args){
        Scanner calc = new Scanner(System.in);

        System.out.println("Enter mass value:");
        int M = calc.nextInt();

        System.out.println("Enter volume value:");
        int V = calc.nextInt();

        float D = M / V;
        System.out.println("The density is:\n"+ D);
        calc.close();

    }
}