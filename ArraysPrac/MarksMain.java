public class MarksMain {
    static Marks[] mks; // Declaring an array of marks.

    public static void main(String[] args) {
        // Calling the createMarks() method
        mks = createMarks();
        // Calling the method to process the array
        processMarks(mks);
    } // End of main

    // A method that receives an array of Marks
    public static void processMarks(Marks[] marks) {
        for (int j = 0; j < marks.length; j++) {
            int tcats = marks[j].getCat1() + marks[j].getCat2();
            int texam = tcats + marks[j].getExam();
            String gde = marks[j].grading();
            String out = "\t" + marks[j].getCat1() + "\t" + marks[j].getCat2() + "\t" + tcats + "\t" + marks[j].getExam()
                    + "\t" + texam + "\t" + gde;
            System.out.format("$10s%n", out);
        } // End for loop
    } // End of Method

    // A method that creates and returns an array of Marks
    public static Marks[] createMarks() {
        Marks[] mk = new Marks[7]; // Marks for the seven subjects
        // Populating the array with Marks objects
        for (int i = 0; i < mk.length; i++) {
            mk[i] = new Marks(); // Calling the Marks constructor
        }
        return mk;
    } // End for method createMarks
} // End of Class MarksMain
