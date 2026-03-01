public class RectangleX {
//makes a regular rectangle    
/*public static void main(String[] args) {
    for(int x=1; x<=10;x++){
    for(int y=1; y<=10;y++) {
        System.out.print("X"+" ");

    }//end of for(y)
        System.out.println("\n");  
    }//end of for(x)
}*/

//makes a right angle triangle
// public static void main(String[] args) {
//     for(int x=1; x<=10;x++){
//     for(int y=1; y<=x;y++) {
//         System.out.print("X"+" ");
        
//     }//end of for(y)
//         System.out.println("\n");  
//     }//end of for(x)
// }

//makes an inverted right angle triangle
// public static void main(String[] args) {
//     for(int x=1; x<=10;x++){
//     for(int y=10; y>=x;y--) {
//         System.out.print("X"+" ");
        
//     }//end of for(y)
//         System.out.println("\n");  
//     }//end of for(x)
// }

//makes an right angle triangle starting from the right side
public static void main(String[] args) {
    int size=9;
    for(int x=0; x<=size;x++){//defines number of lines that will be there together with size
    for(int y=0; y<=(size-x-1);y++) {//defines the number of spaces before the X is printed hence aligning to the right
        System.out.print("  ");
    }//end of for(y)
    for(int z=0; z<=x; z++){//prints X
        System.out.print("X ");
    }//end of for(z)    
        System.out.println("\n");  
    }//end of for(x)
}

//makes an inverted right angle triangle
// public static void main(String[] args) {
//     for(int x=1; x<=10;x++){
//     for(int y=10; y>=x;y--) {
//         System.out.print("X"+" ");
        
//     }//end of for(y)
//         System.out.println("\n");  
//     }//end of for(x)
// }




}//End of class