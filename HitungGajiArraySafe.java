import java.util.Scanner;
import java.text.DecimalFormat;

public class HitungGajiArraySafe {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,###");

        // Array gaji pokok berdasarkan golongan (pakai long untuk aman)
        long[] gajiPokok = {5_000_000L, 6_500_000L, 9_500_000L};

        // Array persen lembur (double)
        double[] persenLembur = {0.30, 0.32, 0.34, 0.36, 0.38};

        System.out.print("Masukkan Golongan (A/B/C): ");
        char gol = input.next().toUpperCase().charAt(0);

        int indexGol = -1;
        if (gol == 'A') indexGol = 0;
        else if (gol == 'B') indexGol = 1;
        else if (gol == 'C') indexGol = 2;
        else {
            System.out.println("Golongan tidak valid!");
            input.close();
            return;
        }

        System.out.print("Masukkan Jam Lembur (0 jika tidak ada): ");
        int jam = input.nextInt();

        if (jam < 0) {
            System.out.println("Jam lembur tidak boleh negatif!");
            input.close();
            return;
        }

        // Tentukan indeks persen lembur
        int indexLembur;
        if (jam == 0) {
            indexLembur = -1; // tidak lembur
        } else if (jam == 1) {
            indexLembur = 0;
        } else if (jam == 2) {
            indexLembur = 1;
        } else if (jam == 3) {
            indexLembur = 2;
        } else if (jam == 4) {
            indexLembur = 3;
        } else { // jam >= 5
            indexLembur = 4;
        }

        // Hitung gaji lembur dengan pengecekan
        double gajiLembur = 0.0;
        if (indexLembur != -1) {
            // cast ke double agar perhitungan presisi
            gajiLembur = persenLembur[indexLembur] * (double) gajiPokok[indexGol];
        }

        double total = (double) gajiPokok[indexGol] + gajiLembur;

        // Tampilkan hasil rapi
        System.out.println("\n===== HASIL PERHITUNGAN GAJI =====");
        System.out.println("Golongan          : " + gol);
        System.out.println("Gaji Pokok        : Rp " + df.format(gajiPokok[indexGol]));
        System.out.println("Jam Lembur        : " + jam + " jam");
        System.out.println("Gaji Lembur       : Rp " + df.format((long) gajiLembur));
        System.out.println("Total Penghasilan : Rp " + df.format((long) total));

        input.close();
    }
}
