public class SelectionSort {
    public static void main(String[] args) {

        int[] nilai = {67, 88, 74, 91, 83, 59, 77, 96, 68, 85};

        // Data awal
        System.out.println("Data sebelum sorting:");
        for (int n : nilai) {
            System.out.print(n + " ");
        }

        // Proses Selection Sort (Descending)
        for (int i = 0; i < nilai.length - 1; i++) {

            int posisiMax = i;

            // Cari nilai terbesar
            for (int j = i + 1; j < nilai.length; j++) {
                if (nilai[j] > nilai[posisiMax]) {
                    posisiMax = j;
                }
            }

            // Tukar posisi
            int temp = nilai[posisiMax];
            nilai[posisiMax] = nilai[i];
            nilai[i] = temp;
        }

        // Hasil
        System.out.println("\n\nData setelah Selection Sort (Descending):");
        for (int x : nilai) {
            System.out.print(x + " ");
        }
    }
}