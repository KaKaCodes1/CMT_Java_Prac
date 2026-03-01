public class tens {
    public static void main(String[] args) {
        // int count=1;
        //     for (int i=1;i<=148;i++){
        //         if(count%10==0){
        //         System.out.print(i+"\t");
        //         i++;
        //         count++;
        //         }
        //         System.out.println();
        //     }

        // for(int count=1;count%10==0;count++){
        //     for (int i=1;i<=148;i++){
        //         System.out.print(i+"\t"); 
        //         if(count%10==0){
        //             System.out.println();
        //         }
        // }
        // System.out.println();
        // }
//using for loop
// int column=10;
// for (int i=1;i<=148;i++){
//     System.out.print(i+"\t"); 
//     if(i%column==0){
//         System.out.println();
//     }
// }

//using do while
int i=1;
do{
    System.out.print(i+"\t");
    if(i%10==0){
        System.out.println();
    }
    i++;
}
while(i<=148);
    }//end of main
}//end of class