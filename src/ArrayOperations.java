/**
 * Kelas ArrayOperations
 * Berisi kumpulan operasi dasar pada array primitif (int[]):
 * traversal, pencarian (linear & binary search), penyisipan, dan penghapusan.
 *
 * Catatan kompleksitas (Big-O):
 * - traversal      : O(n)
 * - linearSearch   : O(n)
 * - binarySearch   : O(log n)   -> array HARUS sudah terurut
 * - insert         : O(n)       -> karena elemen di sebelah kanan harus digeser
 * - delete         : O(n)       -> karena elemen di sebelah kanan harus digeser
 */
public class ArrayOperations {

    /**
     * Menampilkan seluruh isi array ke layar dalam format [a, b, c, ...]
     */
    public static void traversal(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        System.out.println(sb.toString());
    }

    /**
     * Pencarian linear: mengecek elemen satu per satu dari awal sampai akhir.
     * Tidak memerlukan array terurut. Kompleksitas: O(n)
     *
     * @return indeks elemen jika ditemukan, -1 jika tidak ditemukan
     */
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Pencarian binary: membagi dua area pencarian setiap iterasi.
     * SYARAT: array harus sudah terurut menaik (ascending).
     * Kompleksitas: O(log n)
     *
     * @return indeks elemen jika ditemukan, -1 jika tidak ditemukan
     */
    public static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    /**
     * Menyisipkan sebuah nilai ke posisi indeks tertentu.
     * Karena array di Java berukuran tetap, dibuat array baru berukuran +1,
     * lalu elemen digeser menggunakan System.arraycopy() (lebih efisien
     * dibanding menggeser elemen satu per satu dengan loop manual).
     * Kompleksitas: O(n)
     *
     * @return array baru hasil penyisipan
     */
    public static int[] insert(int[] arr, int index, int value) {
        if (index < 0 || index > arr.length) {
            throw new IndexOutOfBoundsException("Indeks penyisipan tidak valid: " + index);
        }

        int[] newArr = new int[arr.length + 1];

        // salin elemen sebelum posisi sisip
        System.arraycopy(arr, 0, newArr, 0, index);
        // taruh nilai baru
        newArr[index] = value;
        // salin sisa elemen setelah posisi sisip, digeser 1 ke kanan
        System.arraycopy(arr, index, newArr, index + 1, arr.length - index);

        return newArr;
    }

    /**
     * Menghapus elemen pada indeks tertentu.
     * Dibuat array baru berukuran -1, elemen digeser menggunakan
     * System.arraycopy().
     * Kompleksitas: O(n)
     *
     * @return array baru hasil penghapusan
     */
    public static int[] delete(int[] arr, int index) {
        if (index < 0 || index >= arr.length) {
            throw new IndexOutOfBoundsException("Indeks penghapusan tidak valid: " + index);
        }

        int[] newArr = new int[arr.length - 1];

        // salin elemen sebelum posisi hapus
        System.arraycopy(arr, 0, newArr, 0, index);
        // salin elemen setelah posisi hapus, digeser 1 ke kiri
        System.arraycopy(arr, index + 1, newArr, index, arr.length - index - 1);

        return newArr;
    }
}