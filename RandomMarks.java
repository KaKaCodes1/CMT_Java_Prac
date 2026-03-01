class RandomMarks{
    public static void main(String []args){
        int marks;
        marks = 20 + (int)(Math.ceil(Math.random()*75));
        System.out.println("Your marks are " +marks);
        String str;
        str= (marks >= 40) ? String.valueOf("Pass") : String.valueOf("Fail");
        System.out.println("Your grade is " +str);
    }
}