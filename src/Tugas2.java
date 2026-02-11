import java.util.Scanner;

public class Tugas2 {
    static Scanner sc = new Scanner(System.in);
    static String[][] jadwal;
    static int n;

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah jadwal kuliah: ");
        n = sc.nextInt();
        sc.nextLine();

        jadwal = new String[n][4];

        inputJadwal();
        tampilSemua();

        System.out.print("\nMasukkan hari yang ingin dicari: ");
        String hari = sc.nextLine();
        tampiHari(hari);

        System.out.print("\nMasukkan nama mata kuliah yang ingin dicari: ");
        String mk = sc.nextLine();
        tampilMatkul(mk);
    }

    static void inputJadwal() {
        for (int i = 0; i < n; i++) {
            System.out.println("\nJadwal ke-" + (i + 1));
            System.out.print("Nama Mata Kuliah\t: ");
            jadwal[i][0] = sc.nextLine();
            System.out.print("Ruang\t\t\t: ");
            jadwal[i][1] = sc.nextLine();
            System.out.print("Hari\t\t\t: ");
            jadwal[i][2] = sc.nextLine();
            System.out.print("Jam\t\t\t: ");
            jadwal[i][3] = sc.nextLine();
        }
    }

    static void tampilSemua() {
        System.out.println("\nDAFTAR JADWAL KULIAH");
        System.out.println("No\tMata Kuliah\tRuang\tHari\tJam");
        System.out.println("================================================");

        for (int i = 0; i < n; i++) {
            System.out.println(
                (i + 1) + "\t" +
                jadwal[i][0] + "\t\t" +
                jadwal[i][1] + "\t" +
                jadwal[i][2] + "\t" +
                jadwal[i][3]
            );
        }
    }

    static void tampiHari(String hari) {
        System.out.println("\nJADWAL HARI " + hari.toUpperCase());
        System.out.println("No\tMata Kuliah\tRuang\tJam");
        System.out.println("================================================");

        int no = 1;
        boolean ada = false;

        for (int i = 0; i < n; i++) {
            if (jadwal[i][2].equalsIgnoreCase(hari)) {
                System.out.println(
                    no++ + "\t" +
                    jadwal[i][0] + "\t\t" +
                    jadwal[i][1] + "\t" +
                    jadwal[i][3]
                );
                ada = true;
            }
        }

        if (!ada) {
            System.out.println("Data tidak ditemukan.");
        }
    }

    static void tampilMatkul(String mk) {
        System.out.println("\nJADWAL MATA KULIAH " + mk.toUpperCase());
        System.out.println("No\tRuang\tHari\tJam");
        System.out.println("================================================");

        int no = 1;
        boolean ada = false;

        for (int i = 0; i < n; i++) {
            if (jadwal[i][0].equalsIgnoreCase(mk)) {
                System.out.println(
                    no++ + "\t" +
                    jadwal[i][1] + "\t" +
                    jadwal[i][2] + "\t" +
                    jadwal[i][3]
                );
                ada = true;
            }
        }

        if (!ada) {
            System.out.println("Data tidak ditemukan.");
        }
    }
}
