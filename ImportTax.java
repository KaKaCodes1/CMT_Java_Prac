import java.util.Scanner;
class ImportTax{
    public static void main(String []args){
        Scanner Tax = new Scanner(System.in);

        System.out.println("Enter the value of the imported good:");
        float Value = Tax.nextFloat();
        System.out.println("The value of the imported good: "+Value+" Ksh");

        float CDuty =(float) (0.3 * Value);
        System.out.println("The Custom Duty is: "+CDuty+" Ksh");

        float PTax =(float) (0.2 * (Value + CDuty));
        System.out.println("The Purchase Tax is: "+PTax+" Ksh");

        float PercentCharged = ((CDuty + PTax) / Value) * 100;
        System.out.println("The Total Percentage Charged is: "+PercentCharged+"%");
        Tax.close();
    }
}