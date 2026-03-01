import java.util.*;
public class OddEven {
    public static void main (String []args){
        String lbl1="Even";
        String lbl2="Odd";
        System.out.println(String.format("%4s %4s",lbl1,lbl2));
        aa:
        for(int ev=1;ev<101;ev++){
        bb:
        for(int od=1;od<101;od++){
            if(ev%2==0 && od%2==1){
                break bb;
            }
             System.out.println(String.format("%4s %4s",ev,od));
        }//end of bb
        }//end of aa

    }
}
