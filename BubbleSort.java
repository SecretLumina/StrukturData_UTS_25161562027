public class BubbleSort {

    public static void main(String[] args) {
        
        int[] nilai = {67, 88, 74, 91, 83, 59, 77, 96, 68, 85};

        //tampilkan data awal
        System.out.println("Data seebelum sorting");
        for (int n : nilai) {
            System.out.println(n + " ");
        }
        // Proses Bubble Sort (Descending)
        for (int i = 0; i < nilai.length; i++) {
            for (int j = 0; j < nilai.length - 1 - i; j++) {
                
                //Tukar Jika NIlai Kiri Lebih Kecil
                if (nilai[j] < nilai[j + 1]) {
                    int temp = nilai[j];
                    nilai[j] = nilai [j + 1];
                    nilai[j + 1] = temp;
                }
            }
        }
        // Hasil setelah sorting
        System.out.println("\n\nData setelah Bubble Sort (Descending):");
        for (int x : nilai) {
            System.out.println(x + " ");
        }
    }
}