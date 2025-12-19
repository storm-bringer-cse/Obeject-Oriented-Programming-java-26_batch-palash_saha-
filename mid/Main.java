// Question:
// An array is called a Sub Array if every element of the array is greater than the sum of all elements that come after it.
// Write a program (or method) that takes an integer array as input and checks whether the given array is a Sub Array or not.
// If the array satisfies the condition, return 1.
// Otherwise, return 0.
// Example:
// Input: {13, 6, 3, 2}
// Output: 1
// Input: {11, 5, 3, 2}
// Output: 0

// This Programme is Solved By Ridwan Ahmed{315241092}
public class Main {
public static int isSub(int[] arr) {
        int n = arr.length;
         for (int i = 0; i < n - 1; i++) {
            int sum = 0;

            for (int j = i + 1; j < n; j++) {
                sum += arr[j];
            }

            if (arr[i] <= sum) {
                return 0; 
            }
        }

        return 1; 
    }

    public static void main(String[] args) {

        int[] a = {13, 6, 3, 2};
        int[] b = {11, 5, 3, 2};

        System.out.println(isSub(a)); 
        System.out.println(isSub(b)); 
    }
}
