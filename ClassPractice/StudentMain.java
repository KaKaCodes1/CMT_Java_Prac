import java.util.Scanner;

class Student{
    Scanner sc = new Scanner(System.in);
    //data members
    String name;
    int stdNo;
    String gender;

    //constructor
    Student(){
        this.name=name;
        this.stdNo=stdNo;
        this.gender=gender;
    }

    //method members
    public String getName(){
        return name;
    }
    public int getStdNo(){
        return stdNo;
    }
    public String getGender(){
        return gender;
    }
    //method for creating objects
    public static Student getStudent(){
        Student std = new Student();
        return std;
    }
    public void setDetails(){
        System.out.println("Enter the name: ");
        name= sc.nextLine();
        System.out.println("Enter student gender: ");
        gender=sc.nextLine();
        System.out.println("Enter student no: ");
        stdNo= sc.nextInt();
    }
    public void printDetails(Student std){
        System.out.println("Student name: "+std.getName());
        System.out.println("Student number: "+std.getStdNo());
        System.out.println("Student gender: "+std.getGender());
    }

}
public class StudentMain{
    public static void main(String[] args) {
        Student std1 = Student.getStudent();
        std1.setDetails();
        std1.printDetails(std1);
    }
}
