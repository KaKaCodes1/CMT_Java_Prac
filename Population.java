class Population{
    public static void main(String []args){
        int total = 14000000;
        int w = (int)((0.55) * total);
        int m = total - w;
        int UnemployedW = (int)((0.75) * w);
        int UnemployedM = (int)((0.55) * m);
        int TotalUnemployed = UnemployedW + UnemployedM;
        int TotalEmployed= total - TotalUnemployed;
        int per= ((TotalUnemployed/total)*100);

        System.out.println("The total population is:\n" +total);
        System.out.println("The total population of women is:\n" +w);
        System.out.println("The total population of men is:\n" +m);
        System.out.println("The total population of unemployed women is:\n" +UnemployedW);
        System.out.println("The total population of unemployed men is:\n" +UnemployedM);
        System.out.println("The total population of employed people is:\n" +TotalEmployed);
        System.out.println("The total population of unemployed people is:\n" +TotalUnemployed);
        System.out.println("The The % population unemployed. is:\n" +per);


    }
}