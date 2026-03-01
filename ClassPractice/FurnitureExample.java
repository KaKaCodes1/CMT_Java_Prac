import java.util.*;
class Furniture{
    Scanner sc=new Scanner(System.in);
    String name;
    String colour;
    int number;
    Furniture(){
        this.name=name;
        this.colour=colour;
        this.number=number;
    }
    public String getName(){
        return name;
    }
    public String getColour(){
        return colour;
    }
    public int getNumber(){
        return number;
    }
    public void setDetails(){
        System.out.println("Enter Name:");
        name=sc.nextLine();
        System.out.println("Enter Colour:");
        colour=sc.nextLine();
        System.out.println("Enter Number:");
        number=sc.nextInt();

    }
    public void infoLables(){
        String lbl1="Name";
        String lbl2="Colour";
        String lbl3="Number";
        System.out.println(String.format("%15s %10s %6s",lbl1,lbl2,lbl3));
    }
    public void printDetails(Furniture fn){
        System.out.println(String.format("%15s %10s %6s",fn.getName(),fn.getColour(),fn.getNumber()));
    }
    public static Furniture[] createArray(){
        Furniture[] fn=new Furniture[2];
        for(int i=0;i<fn.length;i++){
            fn[i]=new Furniture();
            fn[i].setDetails();

        }
        return fn;
    }

    public Furniture createObject(){
        Furniture fn= new Furniture();
        fn.setDetails();
        return fn;
    }

    public static void printAllDetails(Furniture[] fn){
        System.out.println(String.format("%15s %10s %6s","NAME","COLOUR","NUMBER"));
        for(int i=0;i<fn.length;i++){
            System.out.println(String.format("%15s %10s %6s",fn[i].getName(),fn[i].getColour(),fn[i].getNumber())); 
        }
    }



}

public class FurnitureExample {
    public static void main(String[] args) {
        /*
        //For one furniture
        Furniture FBL= new Furniture();
        FBL.setDetails();
        FBL.infoLables();
        FBL.printDetails(FBL); 
         */   
        //USING A METHOD
        


        
        //USING ARRAYS WITHOUT METHODS
        /*
        Furniture [] FBL=new Furniture[2];
        //populate
        for(int i=0;i<FBL.length;i++){
            FBL[i]=new Furniture();
            FBL[i].setDetails(); 
             
        }
        System.out.println(String.format("%15s %10s %6s","NAME","COLOUR","NUMBER"));
        
        //process
        for(int i=0;i<FBL.length;i++){
            System.out.println(String.format("%15s %10s %6s",FBL[i].getName(),FBL[i].getColour(),FBL[i].getNumber()));
        }
        */

        //USING ALL METHODS
        /*
        Furniture[] FBL=Furniture.createArray();
        new Furniture().printAllDetails(FBL);
         */

        //MENU
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("Enter 1 to create a furniture object");
            System.out.println("Enter 2 to print details of a furniture");
            System.out.println("Enter 3 to create furniture array");
            System.out.println("Enter 4 to print details of all furniture");
            System.out.println("Enter 5 to exit the system");

            int choice= sc.nextInt();

            switch(choice){
                case 1:
                Furniture FBL=new Furniture();
                FBL.createObject();
                break;

                case 2:
                FBL.printDetails(FBL); 
                break;

                case 3:
                Furniture[] fbl=Furniture.createArray();
                break;

                case 4:
                Furniture.printAllDetails(fbl);
                break;

                case 5:
                System.out.println("You chose to Exit the system");
                System.exit(0);
                break;

                default:
                System.out.println("Invalid option!");
                break;

            }
        }
    }

}
