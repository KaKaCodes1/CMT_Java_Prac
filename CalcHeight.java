class CalcHeight{
    public static void main (String []args){
        int V = 200 * 1000; //Converting litres to cubic centimeters
        int l = 50;
        int w = 320;
        double h = (double) (V / (l * w));//volume = length * width * height
        System.out.println("Volume of the rectangular tank in cubic centimeters is:\n"+ V);
        System.out.println("Length of the rectangular tank is:\n"+ l);
        System.out.println("Width of the rectangular tank is:\n"+ w);
        System.out.println("Height of the rectangular tank is therefore:\n"+ h);
    }
}