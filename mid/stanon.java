// Question: Stanton Measure
// The Stanton measure of an array is calculated as follows:
// Count the number of times the value 1 appears in the array.
// Let this count be n.
// Count the number of times n appears in the same array.
// The second count is called the Stanton measure of the array.

// Example:
// For the array {1, 4, 3, 2, 1, 2, 3, 2}
// The number of 1s is 2
// the number of times 2 appears is 3
// So, the Stanton measure is 3.
// Task:
// Write a program/function to compute the Stanton measure of a given integer array.

// This Programme is Solved By Ridwan Ahmed{315241092}
public class stanon{

    public static int stantonMeasure(int[] arr) {
        int count1 = 0;

        for (int x : arr) {
            if (x == 1) {
                count1++;
            }
        }

        int stanton = 0;
        for (int x : arr) {
            if (x == count1) {
                stanton++;
            }
        }

        return stanton;
    }
 public static void main(String[] args) {
         int[] a = {1,4,3,2,1,2,3,2};
        System.out.println(stantonMeasure(a)); 
    }
}

