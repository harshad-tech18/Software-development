package Sorting;
public class QuickSort {

    // QuickSort Function
    static void quicksort(int arr[], int low, int high) {

        // Base condition
        if (low < high) {

            int pi = partition(arr, low, high);

            quicksort(arr, low, pi - 1);   // Left side
            quicksort(arr, pi + 1, high); // Right side
        }
    }

    // Partition Function
    static int partition(int arr[], int low, int high) {

        int pivot = arr[high]; // last element as pivot
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j] < pivot) {
                i++;

                // swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // swap pivot element
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    // MAIN METHOD
    public static void main(String[] args) {

        int arr[] = {11, 9, 12, 7, 3};

        System.out.println("Before Sorting:");
        for (int x : arr) {
            System.out.print(x + " ");
        }

        System.out.println();

        // Call QuickSort
        quicksort(arr, 0, arr.length - 1);

        System.out.println("After Sorting:");
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}
