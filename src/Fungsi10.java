public class Fungsi10 {
    public static void main(String[] args) {

        int[][] stokBunga = {
            {10, 5, 15, 7},
            {6, 11, 9, 12},
            {2, 10, 10, 5},
            {5, 7, 12, 9}
        };

        System.out.println("===============================================================");
        System.out.printf(" %-15s  %-17s  %-20s \n",
                "Cabang", "Pendapatan", "Status");
        System.out.println("===============================================================");

        for (int i = 0; i < stokBunga.length; i++) {
            int pendapatan = hitungPendapatan(stokBunga[i]);
            String status = cekStatus(pendapatan);

            System.out.printf(" %-15s  Rp %,14d  %-20s \n",
                    "RoyalGarden " + (i + 1),
                    pendapatan,
                    status);
        }

        System.out.println("===============================================================");
    }

    static int hitungPendapatan(int[] stok) {
        int[] harga = {75000, 50000, 60000, 10000};
        int total = 0;

        for (int i = 0; i < stok.length; i++) {
            total += stok[i] * harga[i];
        }
        return total;
    }

    static String cekStatus(int pendapatan) {
        if (pendapatan > 1500000) {
            return "Sangat Baik";
        } else {
            return "Perlu Evaluasi";
        }
    }
}
