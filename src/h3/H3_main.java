package h3;

import java.util.Arrays;

public class H3_main {
    public static void main(String[] args) {
        int[] test = new int[]{7, 5, 2, 1, 3, 5,9,7,67,754,7557,97};

        for (int i = 0; i < test.length; i++) {
            System.out.print("[" + mergeSort(test)[i] + "] ");
        }
    }

    public static int[] mergeSort(int[] a) {
        if (a.length <= 1) return a;
        else {
            int[] left = Arrays.copyOfRange(a, 0, a.length / 2);
            int[] right = Arrays.copyOfRange(a, a.length / 2, a.length);
            left = mergeSort(left);
            right = mergeSort(right);
            return merge(left, right);
        }
    }

    private static int[] merge(int[] a, int[] b) {
        int[] merged = new int[a.length + b.length];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) merged[k++] = a[i++];
            else merged[k++] = b[j++];
        }

        while (i < a.length) merged[k++] = a[i++];
        while (j < b.length) merged[k++] = b[j++];

        return merged;
    }
}
