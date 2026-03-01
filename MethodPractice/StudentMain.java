import java.util.*;
public class StudentMain {
    Scanner sc= new Scanner(System.in);
    String name;
    String course;
    int stdNo;
    String gender;
    public void setName(String nm){
        this.name=nm;
    }
    public void setCourse(String course){
        this.course=course;
    }
    public void setStdNo(int stdNo){
        this.stdNo=stdNo;
    }
    public void setGender(String gender){
        this.gender=gender;
    }
    public void setDetails(){
        
        System.out.println("Enter Student Name");
        name=sc.nextLine();
        System.out.println("Enter Student Course");
        course=sc.nextLine();
        System.out.println("Enter Student Gender");
        gender=sc.next();
        System.out.println("Enter Student Number");
        stdNo=sc.nextInt();
        sc.nextLine();
        
    }
    public String getName(){
        return name;
    }
    public String getCourse(){
        return course;
    }
    public String getGender(){
        return gender;
    }
    public int getStdNo(){
        return stdNo;
    }

    /*
    //Method for printing details
    public static void printDetails(StudentMain St){
        System.out.println(String.format("%10s %9d %9s %10s",St.getName(),St.getStdNo(),St.getGender(),St.getCourse()));
    } */

    /*
    //Method that receives an object
    public static void printDetails(StudentMain St){
        System.out.println("Student Name: "+St.getName());
        System.out.println("Student Number: "+St.getStdNo());
        System.out.println("Student Course: "+St.getCourse());
    }
    */
    // Method That Creates and Return an Object
    public  StudentMain getStudentMain(){
        StudentMain St=new StudentMain();
        System.out.println("Enter Student Name");
        St.name=sc.nextLine();
        System.out.println("Enter Student Course");
        St.course=sc.nextLine();
        System.out.println("Enter Student Gender");
        St.gender=sc.next();
        System.out.println("Enter Student Number");
        St.stdNo=sc.nextInt();
        sc.nextLine();
        return St;

    }
    public static void printDetails(StudentMain St){
        System.out.println("Student Name: "+St.getName());
        System.out.println("Student Number: "+St.getStdNo());
        System.out.println("Student Course: "+St.getCourse());
  
    }

    public static void main(String[] args) {
        
        StudentMain St1= new StudentMain();
        St1.setDetails();
        printDetails(St1);
         /*StudentMain St2= new StudentMain();
        St2.setDetails();
        StudentMain St3= new StudentMain();
        St3.setDetails();
        */

        /* 
        //For the first method
        String ln1="Name";
        String ln2="StdNo";
        String ln3="Gender";
        String ln4="Course";
        System.out.println(String.format("%10s %9s %9s %10s",ln1,ln2,ln3,ln4));
        printDetails(St1);
        */

        /*printDetails(St2);
        printDetails(St3);*/
    }
    
       
}
