public class PopulationMethods {

        public static void main(String []args){
            int total = 14000000;
            int m = male(total);
            int w = total - m;
            int UnemployedW = femaleUnemployed(w);
            int UnemployedM = maleUnemployed(m);
            int Unemployed = TotalUnemployed(UnemployedW, UnemployedM);
            double PerUnemployed = percentUnemployed(UnemployedW, UnemployedM, total);
            int Employed= TotalEmployed(Unemployed, total);
    
            System.out.println("The total population is:\n" +total);
            System.out.println("The total population of women is:\n" +w);
            System.out.println("The total population of men is:\n" +m);
            System.out.println("The total population of unemployed women is:\n" +UnemployedW);
            System.out.println("The total population of unemployed men is:\n" +UnemployedM);
            System.out.println("The total population of employed people is:\n" +Employed);
            System.out.println("The The % population unemployed. is:\n" +PerUnemployed+"%");

        }
        public static int male(int total){
            return (int)(0.45*total);
        }
        /*
        public static int female(int total){
            return (int)(0.55*total);
        }*/
        public static int femaleUnemployed(int w){
            return (int)(0.75*w);
        }
        public static int maleUnemployed(int m){
            return (int)(0.55*m);
        }
        public static double percentUnemployed(int uw,int um,int total){
            return (double)(((uw+um)/total)*100);
        }
        public static int TotalEmployed(int un,int total){
            return total-(un);
        }
        public static int TotalUnemployed(int uw,int um){
            return (um+um);
        }


}
