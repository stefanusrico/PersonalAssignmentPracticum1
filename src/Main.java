import java.util.ArrayList;
import java.util.Arrays;

/**
 * Kelas Main
 * Titik masuk program. Menjalankan:
 *  1. Demo operasi dasar Array (sesuai contoh output pada soal)
 *  2. Demo operasi dasar ArrayList
 *  3. Perbandingan kinerja Array vs ArrayList untuk beberapa ukuran data
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" DEMO OPERASI ARRAY");
        System.out.println("========================================");

        int[] array = {10, 20, 30, 40, 50};

        System.out.print("Array Traversal: ");
        ArrayOperations.traversal(array);

        int target = 30;
        int idxLinear = ArrayOperations.linearSearch(array, target);
        System.out.println("Pencarian " + target + " dalam Array (Linear Search): Ditemukan di indeks " + idxLinear);

        int idxBinary = ArrayOperations.binarySearch(array, target);
        System.out.println("Pencarian " + target + " dalam Array (Binary Search): Ditemukan di indeks " + idxBinary);

        array = ArrayOperations.insert(array, 2, 25);
        System.out.print("Array setelah penyisipan elemen 25: ");
        ArrayOperations.traversal(array);

        array = ArrayOperations.delete(array, 2);
        System.out.print("Array setelah penghapusan elemen pada indeks 2 (nilai 25): ");
        ArrayOperations.traversal(array);

        System.out.println("\n========================================");
        System.out.println(" DEMO OPERASI ARRAYLIST");
        System.out.println("========================================");

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));

        System.out.print("ArrayList Traversal: ");
        ArrayListOperations.traversal(list);

        int idxList = ArrayListOperations.search(list, target);
        System.out.println("Pencarian " + target + " dalam ArrayList: Ditemukan di indeks " + idxList);

        ArrayListOperations.addElement(list, 60);
        System.out.print("ArrayList setelah menambahkan elemen 60: ");
        ArrayListOperations.traversal(list);

        list.add(2, 25);
        System.out.print("ArrayList setelah penyisipan elemen 25 di indeks 2: ");
        ArrayListOperations.traversal(list);

        ArrayListOperations.removeElement(list, 25);
        System.out.print("ArrayList setelah penghapusan elemen 25: ");
        ArrayListOperations.traversal(list);

        ArrayListOperations.sort(list);
        System.out.print("ArrayList setelah diurutkan (sort): ");
        ArrayListOperations.traversal(list);

        System.out.println("\n========================================");
        System.out.println(" PERBANDINGAN KINERJA ARRAY VS ARRAYLIST");
        System.out.println("========================================");

        // Diuji dengan beberapa ukuran data, termasuk 1000 elemen sesuai saran soal
        Comparison.runComparison(100);
        Comparison.runComparison(1000);
        Comparison.runComparison(10000);

        System.out.println("\nProgram selesai dijalankan.");
    }
}