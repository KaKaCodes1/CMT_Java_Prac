
public class Marks {
    int cat1;
    int cat2;
    int exam;
    Marks(){
        cat1= (int)(Math.ceil(Math.random()*20));
        cat2= (int)(Math.ceil(Math.random()*10));
        exam= (int)(Math.ceil(Math.random()*70));
    }//End of constructor
    public int getCat1(){
    return cat1;
    }//End of geCat1
    public int getCat2(){
    return cat2;
    }//End of geCat2
    public int getExam(){
    return exam;
    }//End of getExam

    public String grading(){
        String gde;
        if(exam>=70)
        gde="A";
        else
        if(exam>=60)
        gde="B";
        else
        if(exam>=50)
        gde="C";
        else
        if(exam>=40)
        gde="D";
        else
        gde="F";
        return gde;
        }
        
        //first example        
//     public static void main(String []args){

//         Marks[]mk= new Marks[7];
//         // Populating the array
//         for(int j=0;j<mk.length;j++){
//             mk[j]=new Marks();// Calling the Marks constructor
//         }
//         // Processing the array
// for(int j=0; j<mk.length; j++){
//     int tcats=mk[j].getCat1()+mk[j].getCat2();
//     int texam=tcats+mk[j].getExam();
//     String gde=mk[j].grading();
//     String out="\t"+mk[j].getCat1()+"\t"+mk[j].getCat2()+"\t"+tcats+"\t"+mk[j].getExam()+"\t"+texam+"\t"+gde;
//     System.out.format(" $%s %n",out);
//     }//End for loop
     
/*Create a method that processes the array */
     public static void main(String []args){
     Marks []mk=new Marks[7];// Marks for seven the seven subjects

     // Populating the array
for(int j=0; j<mk.length; j++){
    mk[j]= new Marks();// Calling the Marks constructor
    }
    // Calling the method to process the array
    processMarks(mk);
    }//End of main

    // A method that receives an array of Marks
    public static void processMarks( Marks [] marks){
    for(int j=0; j<marks.length; j++){
    int tcats=marks[j].getCat1()+marks[j].getCat2();
    int texam=tcats+marks[j].getExam();
    String gde=marks[j].grading();
    String out="\t"+marks[j].getCat1()+"\t"+marks[j].getCat2()+"\t"+tcats+"\t"+marks[j].getExam()
    +"\t"+texam+"\t"+gde;
    System.out.format(" $%10s %n",out);
    }//End for loop


}//End of main
}//End of Class MarksMain

