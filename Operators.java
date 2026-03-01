class Operators{
    public static void main(String []args){
        int i = 2;
        int j = 6;
        System.out.println(i++);//output 2 but increments i by 1
        System.out.println(++i);//output 4, since i was incremented by 1 it is then incremented by 1 again

        System.out.println(j--);//output 6 but decrements i by 1
        System.out.println(--j);//output 4, since i was decremented by 1 it is then decremented by 1 again

        //bitwise operators
        System.out.println(78<<3);
        System.out.println(13>>2);

        //Operator exercise
        int x = 30;
        int y = 10;
        int z = 50;
        int a = 20;
        int b = 45;
        System.out.println(x+=70);
        System.out.println(y*=3);
        System.out.println(z/=2);
        System.out.println((double)(a/=3));
        System.out.println(b%=7);

        System.out.println(13<3 & 40<100);
        System.out.println(13<3 | 40<100);
        System.out.println(13<3 & 40<100);
        System.out.println(13<3 || 40<100);
        //bitwise exclusive OR
        System.out.println((0)^(1));
        System.out.println((3>2)^(2>7));
        //bitwise inclusive OR
        System.out.println((3>2)|(2>7));

        System.out.println(13<<3);
        System.out.println((13<<3)<100);

        System.out.println(Math.pow((13>>2),3));
        System.out.println(Math.pow((13>>2),3)<100);

        int h = 15;
        System.out.println(h++);
        System.out.println(++h);
        System.out.println(h--);
        System.out.println(--h);
        System.out.println(h>>=2);
        System.out.println(h>>>=2);
        System.out.println(Math.pow((h>>=2),3));
        System.out.println(Math.pow((h>>>=2),3)<=100);


    }
}
