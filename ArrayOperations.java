import java.util.Arrays;

public class ArrayOperations {

    // Method untuk menampilkan isi array
    public static void traversal(int[] arr) {
        System.out.println("Array Traversal: " + Arrays.toString(arr));
    }

    // Linear Search
    public static int linearSearch(int[] arr, int key) {

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == key) {
                return i;
            }
        }

        return -1;
    }

    // Binary Search
    public static int binarySearch(int[] arr, int key) {

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            if (arr[mid] == key) {
                return mid;
            }

            if (arr[mid] < key) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }

        }

        return -1;
    }

    // Insert elemen ke array
    public static int[] insertElement(int[] arr, int element, int position) {

        int[] newArray = new int[arr.length + 1];

        System.arraycopy(arr, 0, newArray, 0, position);

        newArray[position] = element;

        System.arraycopy(arr, position, newArray, position + 1, arr.length - position);

        return newArray;
    }

    // Delete elemen dari array
    public static int[] deleteElement(int[] arr, int position) {

        int[] newArray = new int[arr.length - 1];

        System.arraycopy(arr, 0, newArray, 0, position);

        System.arraycopy(arr, position + 1, newArray, position, arr.length - position - 1);

        return newArray;
    }

}