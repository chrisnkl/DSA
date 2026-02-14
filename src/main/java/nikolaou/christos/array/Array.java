package nikolaou.christos.array;

import java.util.Arrays;

public class Array {

    public static void runArray() {
        int[] array = new int[]{10, 100, 50, 28, 12, 17, 300, 25, 76, 48, 598, 12045, 5, 2048, 89};

        System.out.println(findLowest(array));
        System.out.println(Arrays.toString(sortBubble(array)));
    }

    static int findLowest(int[] array) {
        int min = array[0];

        for(int i = 0; i < array.length; i++) {

            if(array[i] < min) min = array[i];

        }
        return min;
    }

    static int[] sortBubble(int[] array) {

        int n = array.length;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {

                if (array[j] > array[j+1]) {
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                    swapped = true;
                }

            }

            if(!swapped) break;
        }

        return array;
    }


}
