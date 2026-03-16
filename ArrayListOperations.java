import java.util.ArrayList;
import java.util.Collections;

public class ArrayListOperations {

    ArrayList<Integer> list = new ArrayList<>();

    // Menambahkan elemen
    public void addElement(int value) {
        list.add(value);
    }

    // Menghapus elemen
    public void removeElement(Integer value) {
        list.remove(value);
    }

    // Mencari elemen
    public int searchElement(int value) {
        return list.indexOf(value);
    }

    // Mengurutkan elemen
    public void sortElements() {
        Collections.sort(list);
    }

    // Menampilkan isi ArrayList
    public void display() {
        System.out.println("ArrayList Traversal: " + list);
    }

}