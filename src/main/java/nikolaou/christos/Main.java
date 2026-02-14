package nikolaou.christos;

import java.util.Arrays;

public class Main {

    static void main() {

        int[] array = new int[]{10, 100, 50, 28, 12, 17, 300, 25, 76, 48, 598, 12045, 5, 2048, 89};

//        System.out.println(findMinValue(array));

//        System.out.println(Arrays.toString(bubbleSort(array)));

//        System.out.println(Arrays.toString(selectionSort(array)));

        System.out.println(Arrays.toString(insertionSort(array)));
    }

    private static int findMinValue(int[] array) {

        int min = array[0];

        for(int i = 0; i < array.length; i++) {

            if(array[i] < min) min = array[i];

        }

        return min;
    }

    private static int[] bubbleSort(int[] array) {

        for(int i = 0 ; i < array.length; i++) {
            boolean swapped = false;

            // Also put i because after each iteration the biggest number is already sorted in the end
            for(int j = 0; j < array.length - i - 1; j++) {
                if(array[j] > array[j+1]) {

                    int temp = array[j+1];

                    array[j+1] = array[j];
                    array[j] = temp;

                    swapped = true;
                }
            }

            // Array is already sorted
            if(!swapped) break;

        }
        return array;
    }

    private static int[] selectionSort(int[] array) {

        for(int i = 0; i < array.length - 1; i++) {
            int minIndex = i;

            for(int j = i + 1; j < array.length; j++) {

                if(array[j] < array[minIndex]) {
                    minIndex = j;
                }

            }

            if(minIndex != i) {
                int temp = array[i];
                array[i] = array[minIndex];
                array[minIndex] = temp;
            }
        }

        return array;
    }

    private static int[] insertionSort(int[] array) {

        for (int i = 1; i < array.length; i++) {
                int temp = array[i];
                int j = i - 1;
                while (j >= 0 && array[j] >= temp) {
                    array[j + 1] = array[j];
                    j--;
                }
                array[j + 1] = temp;
        }
        return array;
    }

}
