package h2;

import java.util.Arrays;

public class H2_main {

    public static int[] change(int[] a, int[] b, int start, int end) {
        if (end <= start) {
            return new int[0];
        }

        if (Arrays.compare(a, b) != 0) {
            return Arrays.copyOf(a, a.length);
        }

                Arrays.sort(a);

        return Arrays.copyOfRange(a, start, end);
    }

    public static void main(String[] args) {
        int[] result1 = change(new int[]{2,7,1,9}, new int[]{5,6,7}, 2, 4);
        int[] result2 = change(new int[]{2,7,1,9}, new int[]{2,7,1,9}, 2, 4);
        int[] result3 = change(new int[]{2,7,1,9}, new int[]{2,7,1,9}, 3, 2);

        System.out.println(Arrays.toString(result1)); // [2, 7, 1, 9]
        System.out.println(Arrays.toString(result2)); // [7, 9]
        System.out.println(Arrays.toString(result3)); // []
    }
}
