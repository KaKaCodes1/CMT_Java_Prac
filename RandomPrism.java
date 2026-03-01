class RandomPrism{
    public static void main (String []args){
        System.out.println("Length\tWidth\tHeight\tS.Area\tVolume\tCapacity");
        for(int x=0; x<=10; x++){
            int l = (int)(Math.ceil(Math.random()*100));
            int w = (int)(Math.ceil(Math.random()*100));
            int h = (int)(Math.ceil(Math.random()*100));

            int SA = 2*((l*w)+(w*h)+(l*h));
            int vol = l*w*h;
            float cap = vol/1000;

            System.out.println(l+"\t"+w+"\t"+h+"\t"+SA+"\t"+vol+"\t"+cap);
        }
    }
}
    

