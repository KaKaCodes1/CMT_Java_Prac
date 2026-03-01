class MathMethods{
    public static void main(String []args){
        int x = 4;
        int m = 3;
        
        System.out.println(Math.max(x,m));
        System.out.println(Math.min(x,m));
        System.out.println(Math.pow(x,m));
        System.out.println(Math.sqrt(Math.pow(m,x)));

        //Math.random
        System.out.println(Math.random());// Generating any random value between 0 and 1 ( 1 exclusive)
        System.out.println(Math.random()*10);// Generating any random value between 0 and 9.9999
        System.out.println(Math.random()*100);// Generating any random value between 0 and 99.9999
        System.out.println(Math.ceil(Math.random()*10));//Generating any random value between 0 and 10
        System.out.println(5 +Math.ceil(Math.random()*20));//Generating any random value between 5 and 20

        //Results
        System.out.println("..");

    }
}