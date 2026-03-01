import java.util.Scanner;
public class ExcExample {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.println("Enter input");
 double number = input.nextDouble();
 double offset= 1+Math.floor(Math.random()*20);
 double out= offset+Math.ceil(Math.random()*offset);
System.out.println(out);
input.close();
}
}
