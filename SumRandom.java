public class SumRandom {
public static void main(String []args){
    double val= 13.7 + Math.random()*44;
    System.out.println(val);
    int sum = 0;
    for(int count = 1;count<=20;count++){
        int x = (int)(2+Math.ceil(Math.random()*27));
        sum+=x;
        System.out.println(count+". "+x);
    }
    System.out.println("The sum is:"+sum);
}
}
