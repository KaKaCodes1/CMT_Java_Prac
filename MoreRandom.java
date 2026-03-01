/*Draw the Flow chart of a program that will print 50 randomly generated 
integers in the range 6 and 105 in columns of 10 and only if the integer is 
odd. */
public class MoreRandom {

    public static void main(String[] args) {
        // Counter for tracking the number of printed integers
        int counter = 0;
        

        // Generate and print 50 random odd integers in the range 6 and 105
        for (int i = 0; i < 50; i++) {
            // Generate a random number between 6 and 105
            int randomNumber = (int) (Math.random() * 100) + 6;

            // Check if the number is odd
            if (randomNumber % 2 != 0) {
                // Print the number
                System.out.print(randomNumber+"\t");
                // Increment the counter
                counter++;

                // Check if 10 numbers have been printed in a row
                if (counter % 10 == 0) {
                    // Print a new line
                    System.out.println();
                }
            }
        }
    }
}

