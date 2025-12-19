// Program Question

// Write a Java method named sumFactor that accepts an integer array as a parameter and returns its sum factor.

// The sum factor of an array is defined as the number of times the sum of all elements of the array appears as an element in the array.

// Rules:
// If the array is empty or null, the method should return 0.
// The method should return an integer value.

// Examples:
// If the array is {3, 0, 2, -5, 0}
// Sum of elements = 0
// 0 appears 2 times
// Output: 2
// If the array is {9, -3, -3, -1, -1}
// Sum of elements = 1
// 1 does not appear in the array
// Output: 0
// If the array is {1}
// Sum of elements = 1
// 1 appears 1 time
// Output: 1
// If the array is {0, 0, 0}
// Sum of elements = 0
// 0 appears 3 times
// Output: 3

// This Programme is Solved By Ridwan Ahmed{315241092}
public class SumFactorExample {

    public static int sumFactor(int[] a) {
        if (a == null || a.length == 0) {
            return 0; 
        }
        int sum = 0;

        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }

        int count = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] == sum) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] a1 = {3, 0, 2, -5, 0};
        int[] a2 = {9, -3, -3, -1, -1};
        int[] a3 = {1};
        int[] a4 = {0, 0, 0};

        System.out.println(sumFactor(a1)); 
        System.out.println(sumFactor(a2)); 
        System.out.println(sumFactor(a3)); 
        System.out.println(sumFactor(a4)); 
    }
}
