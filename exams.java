import java.util.*;
public class exams {
    public static void main(String []args){
        System.out.println(String.format("%-4s %-4s %-4s %-5s %-5s","CAT1","CAT2","EXAM","TOTAL","GRADE"));
        int avtotal=0;
        int average=0;

        for(int count=1;count<=8;count++){
        int cat1= (int)(Math.ceil(Math.random()*10)); 
        int cat2= (int)(Math.ceil(Math.random()*20));
        int exam= (int)(Math.ceil(Math.random()*70));
        int total= cat1 + cat2 + exam;
        String grade="";
        
        
        //System.out.println(total);
        if (total>=80){
            grade="A";
        }
        else if (total>=60 && total<=79){
            grade="B";
        }
        else if (total>=50 && total<=59){
            grade="C";
        }
        else if (total>=40 && total<=49){
            grade="D";
        }
        else if (total<=39){
            grade="F";
        }
        avtotal+=total;
        average= avtotal/8;
        
        System.out.println(String.format("%-4s %-4s %-4s %-5s %-5s",cat1,cat2,exam,total,grade));
                
        }
                
        System.out.println("Your average is: "+ average);

    }
}
