import java.util.ArrayList;
import java.util.Collections;

/**
 * Kelas ArrayListOperations
 * Berisi kumpulan operasi dasar pada ArrayList<Integer>:
 * traversal, penambahan, penghapusan, pencarian, dan pengurutan.
 *
 * Catatan kompleksitas (Big-O):
 * - traversal      : O(n)
 * - addElement     : O(1) amortized (menambah di akhir)
 * - removeElement  : O(n)  -> perlu mencari nilai dulu, lalu menggeser elemen
 * - search         : O(n)
 * - sort           : O(n log n) -> Collections.sort() menggunakan TimSort
 */
public class ArrayListOperations {

    /**
     * Menampilkan seluruh isi ArrayList ke layar.
     */
    public static void traversal(ArrayList<Integer> list) {
        System.out.println(list.toString());
    }

    /**
     * Menambahkan sebuah elemen ke akhir ArrayList.
     */
    public static void addElement(ArrayList<Integer> list, int value) {
        list.add(value);
    }

    /**
     * Menghapus elemen berdasarkan NILAI (bukan indeks) dari ArrayList.
     * Menggunakan Integer.valueOf() agar overload remove(Object) yang dipanggil,
     * bukan remove(int index).
     *
     * @return true jika elemen ditemukan & berhasil dihapus, false jika tidak ada
     */
    public static boolean removeElement(ArrayList<Integer> list, int value) {
        return list.remove(Integer.valueOf(value));
    }

    /**
     * Mencari indeks sebuah nilai dalam ArrayList.
     *
     * @return indeks elemen jika ditemukan, -1 jika tidak ditemukan
     */
    public static int search(ArrayList<Integer> list, int value) {
        return list.indexOf(value);
    }

    /**
     * Mengurutkan ArrayList secara menaik (ascending) menggunakan Collections.sort().
     */
    public static void sort(ArrayList<Integer> list) {
        Collections.sort(list);
    }
}