import java.util.Scanner;
class ScannerTest{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in); //creates a scanner object; sc is the object
        
        System.out.println("Enter First name");
        String fname = sc.next();

        System.out.println("Enter student number");
        int stnum = sc.nextInt();

        System.out.println("Enter your school fees");
        double fee = sc.nextDouble();

        System.out.println("Student Number:"+stnum+" name:"+fname+" School Fees:"+fee);
        sc.close();

        /*String input = "10 tea 20 coffee 30 tea biscuits";
        Scanner s = new Scanner(input).useDelimiter("\\s");
        System.out.println(s.nextInt());
        System.out.println(s.next());
        System.out.println(s.nextInt());
        System.out.println(s.next());
        s.close();

        Scanner myObj = new Scanner(System.in);

        System.out.println("Enter value of x");
        int x = myObj.nextInt();

        System.out.println("Enter value of y");
        int y = myObj.nextInt();

        int z = x%y;
        System.out.println("x % y is " + z);
        myObj.close();*/

    }
}