import java.util.Scanner;
class ExchangeRate{
    public static void main(String []args){
        Scanner ExRate = new Scanner(System.in);

        System.out.println("Enter amount in Ksh");
        float Ksh = ExRate.nextFloat();
        System.out.println("Amount entered in Ksh: "+Ksh+"Ksh");

        float Ush = Ksh * 24;
        System.out.println("Amount entered in Ush: "+Ush+"Ush");

        float Dollar = Ush / 1950;
        System.out.println("Amount entered in US Dollars: "+Dollar+"$");

        ExRate.close();

    }
}