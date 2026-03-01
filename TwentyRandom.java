public class TwentyRandom {
    public static void main(String []args){
        int sum = 0;
        for(int count = 1;count<=20;count++){
            int x = (int)(-5 + Math.ceil(Math.random()*56));
            sum += x;
            System.out.println(count+". "+x);
        }
        System.out.println("Total Sum: "+sum);
    }

}
