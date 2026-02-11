import java.util.Scanner;

public class Array10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] matkul = {
            "Pancasila",
            "Konsep Teknologi Informasi",
            "Critical Thinking dan Problem Solving",
            "Matematika Dasar",
            "Bahasa Inggris",
            "Dasar Pemrograman",
            "Praktikum Dasar Pemrograman",
            "Keselamatan dan Kesehatan Kerja"
        };

        int[] sks = {2, 3, 2, 3, 2, 3, 1, 2};
        double[] nilaiAngka = new double[matkul.length];
        String[] nilaiHuruf = new String[matkul.length];
        double[] bobot = new double[matkul.length];

        double totalBobotSKS = 0;
        int totalSKS = 0;

        System.out.println("==============================================================");
        System.out.println("Program Menghitung IP Semester");
        System.out.println("==============================================================");


        for (int i = 0; i < matkul.length; i++) {
            System.out.print("Masukkan nilai angka untuk MK " + matkul[i] + ": ");
            nilaiAngka[i] = sc.nextDouble();
        }

        for (int i = 0; i < matkul.length; i++) {
            if (nilaiAngka[i] > 80 && nilaiAngka[i] <= 100) {
                nilaiHuruf[i] = "A";
                bobot[i] = 4.0;
            } else if (nilaiAngka[i] > 73 && nilaiAngka[i] <= 80) {
                nilaiHuruf[i] = "B+";
                bobot[i] = 3.5;
            } else if (nilaiAngka[i] > 65 && nilaiAngka[i] <= 73) {
                nilaiHuruf[i] = "B";
                bobot[i] = 3.0;
            } else if (nilaiAngka[i] > 60 && nilaiAngka[i] <= 65) {
                nilaiHuruf[i] = "C+";
                bobot[i] = 2.5;
            } else if (nilaiAngka[i] > 50 && nilaiAngka[i] <= 60) {
                nilaiHuruf[i] = "C";
                bobot[i] = 2.0;
            } else if (nilaiAngka[i] > 39 && nilaiAngka[i] <= 50) {
                nilaiHuruf[i] = "D";
                bobot[i] = 1.0;
            } else {
                nilaiHuruf[i] = "E";
                bobot[i] = 0.0;
            }

            totalBobotSKS += bobot[i] * sks[i];
            totalSKS += sks[i];
        }

        double ip = totalBobotSKS / totalSKS;
        System.out.println("==============================================================");
        System.out.println("Hasil Konversi Nilai");
        System.out.println("==============================================================");

        System.out.printf("%-40s %-12s %-12s %-10s\n",
                "MK", "Nilai Angka", "Nilai Huruf", "Bobot");

        for (int i = 0; i < matkul.length; i++) {
            System.out.printf("%-40s %-12.2f %-12s %-10.2f\n",
                    matkul[i], nilaiAngka[i], nilaiHuruf[i], bobot[i]);
        }

        System.out.println("==============================================================");
        System.out.printf("IP Semester : %.2f\n", ip);
    }
}
