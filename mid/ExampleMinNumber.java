// Write a Java program that contains a method named minFunction which takes two integer values as parameters and returns the minimum value between them.
// In the main method:
// Declare two integer variables and assign values to them.
// Call the minFunction by passing the two integers.
// Store the returned value in a variable.
// Display the minimum value on the screen.

// This Programme is Solved By Ridwan Ahmed{315241092}

public class ExampleMinNumber {

    public static void main(String[] args) {

        int a = 11;
        int b = 6;

        int c = minFunction(a, b);

        System.out.println("Minimum Value = " + c);
    }

    public static int minFunction(int n1, int n2) {
        int min;

        if (n1 < n2) {
            min = n1;
        } else {
            min = n2;
        }

        return min;
    }
}
