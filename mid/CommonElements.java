// a[i] == b[i]
// Write a method in Java to find the common elements between two arrays.
// exp
// [1, 8, 3, 2] [4, 2, 6, 1] -> [1, 2]
// [1, 8, 3, 2] [7, 6, 1] -> [1]
// [1, 2] [3, 4] -> [ ]

// This Programme is Solved By Ridwan Ahmed{315241092}

public class CommonElements {

    public static int[] findCommon(int[] a, int[] b) {

        int[] temp = new int[Math.min(a.length, b.length)];
        int index = 0;

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {

                if (a[i] == b[j]) {

                    boolean exists = false;
                    for (int k = 0; k < index; k++) {
                        if (temp[k] == a[i]) exists = true;
                    }

                    if (!exists) temp[index++] = a[i];
                }
            }
        }

        int[] result = new int[index];
        for (int i = 0; i < index; i++) result[i] = temp[i];
        return result;
    }

    public static void main(String[] args) {
        int[] x = {1,8,3,2};
        int[] y = {4,2,6,1};

        int[] common = findCommon(x, y);

        for (int n : common) System.out.print(n + " ");
    }
}
