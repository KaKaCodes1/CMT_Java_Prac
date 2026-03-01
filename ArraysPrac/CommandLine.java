public class CommandLine {
    public static void main(String[] args){
        // for(int i=0; i<args.length; i++){
        //     System.out.println("args[" + i + "]: " +args[i]);
        // }

        //Write a program that can return the sum of all integer values entered as arguments on the command line.
        // int sum=0;    
        // for(int i=0; i<args.length;i++){
        //     sum+=Integer.valueOf(args[i]);
        // }
        
        // System.out.println("The sum is: "+sum);

        //Write a program that can return the maximum of all integer values entered as arguments on the command line.
        int maxm=0;
        for(int i=0;i<args.length;i++){
           // maxm=(int)(Math.max(Double.valueOf(args[0]), Double.valueOf(args[0+i])));
            maxm=(int)(Math.max(Double.valueOf(args[0]), Double.valueOf(args[i])));
        }
        System.out.println("The maximum is: "+maxm);

        //Write a program that can return the sum of the maximum and minimum of all integer values entered as arguments on the command line.
        // int maxm=0;
        // int minm=0;
        // for(int i=0; i<args.length;i++){
        //     maxm=(int)(Math.max(Double.valueOf(args[0]), Double.valueOf(args[0+i])));
        //     minm=(int)(Math.min(Double.valueOf(args[0]), Double.valueOf(args[0+i])));

        // }
        // int sum=maxm+minm;
        // System.out.println("Sum of max & min: "+sum);
    }
}
