import java.util.*;

class Furniture{
    String name;
    String material;
    int price;

    Furniture(String name, String material ,int price ){
        this.name=name;
        this.material=material;
        this.price=price;
        
    }


    public String getName(){
        return name;
    }
    public String getMaterial(){
        return name;
    }
    public int getPrice(){
        return price;
    }
    
}

public class FurnitureExampl{
    static Furniture[] FurnitureArray=new Furniture[2];
        static Scanner sc=new Scanner(System.in);

    public static void main(String[] args){
        menu();    
    }//end of main method

    //method to create an object FBL and also populate and print it out 
    public static void CreateObject() {
        Furniture FBL = new Furniture("Table", "Wood", 2000);
        System.out.println(String.format("%15s %15s %15d", FBL.name, FBL.material, FBL.price));
    }
    


    //method to create an array, populate it then store
    public static Furniture[] CreateAnArray(){
        //Populating the array
        for(int i=0;i<FurnitureArray.length;i++){
            System.out.println("Enter the Furniture name");
            String name=sc.next();
            System.out.println("Enter the material of the Furniture");
            String material=sc.next();
            System.out.println("Enter the price of the material");
            int price=sc.nextInt();
            FurnitureArray[i]=new Furniture(name, material, price);
        }
        return FurnitureArray;
    }

    public static void Printdetails(Furniture[] FurnitureArray) {
        //System.out.println("Furniture Name \t Furniture Material \t Furniture Price");
        for (int i = 0; i < FurnitureArray.length; i++) {
            System.out.println(String.format("%15s %15s %15d", FurnitureArray[i].name, FurnitureArray[i].material, FurnitureArray[i].price));
        }
        //System.out.println(""); // Add a new line after printing details
    }


    public static void menu(){
        try {
            while (true) {
                System.out.println("Enter 1 to create a furniture object");
                System.out.println("Enter 2 to print details of a furniture");
                System.out.println("Enter 3 to create furniture array");
                System.out.println("Enter 4 to print details of all furniture");
                System.out.println("Enter 5 to exit the system");

                int option = sc.nextInt();
                switch (option) {
                    case 1:
                        CreateObject();
                        break;
                    case 2:
                        Printdetails();
                        break;
                    case 3:
                        CreateAnArray();
                        break;
                    case 4:
                        Printdetails(FurnitureArray);
                        break;
                    case 5:
                        System.out.println("Thank you for using the system!");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Enter a valid option!");
                        break;
                }//end of switch statement 
            }//end of while statement 
        }//end of try statement 
        catch (InputMismatchException e) {
            System.out.println("Enter a valid option");
            menu(); // calling the menu again
        }//end of catch statement 
    }//end of menu

}//end of class FurnitureExample
