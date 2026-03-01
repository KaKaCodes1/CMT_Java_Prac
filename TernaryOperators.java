class TernaryOperators{
    public static void main(String []args){
        int marks;
        marks = 56;
        char grade = (marks >=40) ? 'P':'F';
        System.out.println("Your grade is " +grade );

        String str;
        marks= 34;
        str= (marks >=40) ? String.valueOf("Pass"): String.valueOf("Fail");
        System.out.println("Your grade is " +str);
    }
}
