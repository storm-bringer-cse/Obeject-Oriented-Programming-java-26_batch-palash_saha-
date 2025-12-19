// Program Question

// Write a program that takes an array of integers as input.
// The program should calculate:

// X = the sum of all odd numbers in the array

// Y = the sum of all even numbers in the array
// The program must then return the difference (X − Y).
// Conditions
// If the array is empty, return 0.

// Examples
// Input: [1] → Output: 1
// Input: [1, 2] → Output: -1
// Input: [1, 2, 3] → Output: 2
// Input: [1, 2, 3, 4] → Output: -2
// Input: [3, 3, 4, 4] → Output: -2
// Input: [] → Output: 0

// This Programme is Solved By Ridwan Ahmed{315241092}

public class OddEvenDifference {

    public static int oddEvenDifference(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0; 
        }

        int sumOdd = 0;
        int sumEven = 0;

        for (int num : arr) {
            if (num % 2 == 0) {
                sumEven += num; 
            } else {
                sumOdd += num; 
            }
        }

        return sumOdd - sumEven;
    }

    public static void main(String[] args) {
        System.out.println(oddEvenDifference(new int[]{1}));          
        System.out.println(oddEvenDifference(new int[]{1, 2}));       
        System.out.println(oddEvenDifference(new int[]{1, 2, 3}));    
        System.out.println(oddEvenDifference(new int[]{1, 2, 3, 4})); 
        System.out.println(oddEvenDifference(new int[]{3, 3, 4, 4})); 
        System.out.println(oddEvenDifference(new int[]{}));           
    }
}

