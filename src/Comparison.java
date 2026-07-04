import java.util.ArrayList;
import java.util.Random;

/**
 * Kelas Comparison
 * Membandingkan kinerja (waktu eksekusi) antara Array dan ArrayList
 * untuk operasi pencarian, penyisipan, dan penghapusan, menggunakan
 * System.nanoTime() sebagai alat ukur.
 *
 * Hasil ditampilkan dalam bentuk tabel sederhana di konsol.
 */
public class Comparison {

    /**
     * Menjalankan satu skenario perbandingan untuk ukuran data tertentu,
     * lalu mencetak hasilnya dalam bentuk tabel.
     *
     * @param size jumlah elemen data uji
     */
    public static void runComparison(int size) {
        Random rand = new Random(42); // seed tetap agar hasil dapat direproduksi

        int[] array = new int[size];
        ArrayList<Integer> list = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            int val = rand.nextInt(size * 10);
            array[i] = val;
            list.add(val);
        }

        int searchTarget = array[size / 2];
        int insertIndex = size / 2;

        // ---------- PENCARIAN (linear search vs indexOf) ----------
        long t0 = System.nanoTime();
        ArrayOperations.linearSearch(array, searchTarget);
        long t1 = System.nanoTime();
        double arraySearchMs = (t1 - t0) / 1_000_000.0;

        long t2 = System.nanoTime();
        ArrayListOperations.search(list, searchTarget);
        long t3 = System.nanoTime();
        double listSearchMs = (t3 - t2) / 1_000_000.0;

        // ---------- PENYISIPAN ----------
        long t4 = System.nanoTime();
        int[] arrAfterInsert = ArrayOperations.insert(array, insertIndex, 999999);
        long t5 = System.nanoTime();
        double arrayInsertMs = (t5 - t4) / 1_000_000.0;

        long t6 = System.nanoTime();
        list.add(insertIndex, 999999);
        long t7 = System.nanoTime();
        double listInsertMs = (t7 - t6) / 1_000_000.0;

        // ---------- PENGHAPUSAN ----------
        long t8 = System.nanoTime();
        ArrayOperations.delete(arrAfterInsert, insertIndex);
        long t9 = System.nanoTime();
        double arrayDeleteMs = (t9 - t8) / 1_000_000.0;

        long t10 = System.nanoTime();
        list.remove(insertIndex);
        long t11 = System.nanoTime();
        double listDeleteMs = (t11 - t10) / 1_000_000.0;

        printTable(size, arraySearchMs, listSearchMs, arrayInsertMs, listInsertMs, arrayDeleteMs, listDeleteMs);
    }

    private static void printTable(int size,
                                   double arraySearchMs, double listSearchMs,
                                   double arrayInsertMs, double listInsertMs,
                                   double arrayDeleteMs, double listDeleteMs) {
        System.out.println();
        System.out.println("=== Perbandingan Kinerja (ukuran data = " + size + " elemen) ===");
        System.out.printf("%-14s | %-15s | %-15s%n", "Operasi", "Array (ms)", "ArrayList (ms)");
        System.out.println("----------------------------------------------------------");
        System.out.printf("%-14s | %-15.5f | %-15.5f%n", "Pencarian", arraySearchMs, listSearchMs);
        System.out.printf("%-14s | %-15.5f | %-15.5f%n", "Penyisipan", arrayInsertMs, listInsertMs);
        System.out.printf("%-14s | %-15.5f | %-15.5f%n", "Penghapusan", arrayDeleteMs, listDeleteMs);
    }
}