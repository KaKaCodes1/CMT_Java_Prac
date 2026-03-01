public class VariableExample{
    int data = 50;//instance variable
    static int m = 100;//static variable
    public static void main(String []args){
        System.out.println("Working with variables!!");
        //System.out.println(data);//error will be generated data variable is an instance variable
        int a = 5;//local variable
        System.out.println(a);
        System.out.println(m);
        System.out.println("........................");

        // for(int i=1;i<=10;i++){
        //     int v = (int)(-5 + Math.ceil(Math.random()*51));
        //     System.out.println(v);
        // }
        
    }
}
