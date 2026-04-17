public class InsertionSort {
    
    public static void main(String[] args) {
        
        int[] nilai = {67, 88, 74, 91, 83, 59, 77, 96, 68, 85};

        //Data awal
        System.out.println("Data sebelum sorting");
        for (int n : nilai) {
            System.out.println(n + " ");
        }

        //Proses Insertion Sort
        for (int i = 1; i < nilai.length; i++) {
            int current = nilai[i];
            int posisi = i - 1;

            //Geser data yang lebih kecil
            while (posisi >= 0 && nilai[posisi] < current) {
                nilai[posisi + 1] = nilai[posisi];
                posisi--;
            }
            nilai[posisi + 1] = current;
        }

        //Hasil
        System.out.println("\n\nData Setelah Insertion Sort");
        for (int x : nilai) {
            System.out.println(x + " ");
        }
    }
}
