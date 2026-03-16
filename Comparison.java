import java.util.Arrays;

public class Comparison {

    public static void main(String[] args) {

        int[] array = {10, 20, 30, 40, 50};

        ArrayOperations.traversal(array);

        ArrayListOperations arrayList = new ArrayListOperations();

        for (int i : array) {
            arrayList.addElement(i);
        }

        arrayList.display();

        // Linear Search
        long startArray = System.nanoTime();

        int indexArray = ArrayOperations.linearSearch(array, 30);

        long endArray = System.nanoTime();

        System.out.println("Pencarian 30 dalam Array: ditemukan di indeks " + indexArray);

        long startList = System.nanoTime();

        int indexList = arrayList.searchElement(30);

        long endList = System.nanoTime();

        System.out.println("Pencarian 30 dalam ArrayList: ditemukan di indeks " + indexList);

        System.out.println("Waktu eksekusi pencarian pada Array: "
                + (endArray - startArray) / 1000000.0 + " ms");

        System.out.println("Waktu eksekusi pencarian pada ArrayList: "
                + (endList - startList) / 1000000.0 + " ms");

        // Insert
        int[] newArray = ArrayOperations.insertElement(array, 25, 2);

        System.out.println("Array setelah penyisipan elemen 25: " + Arrays.toString(newArray));

        arrayList.addElement(25);

        arrayList.sortElements();

        arrayList.display();

        // Delete
        int[] deletedArray = ArrayOperations.deleteElement(newArray, 2);

        System.out.println("Array setelah penghapusan elemen: " + Arrays.toString(deletedArray));

        arrayList.removeElement(25);

        arrayList.display();

    }
}