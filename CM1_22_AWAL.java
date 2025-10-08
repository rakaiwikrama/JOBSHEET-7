import java.util.Scanner;

public class CM1_22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String ulangi = "YA";

        System.out.println("=== PROGRAM PENILAIAN MATA KULIAH ===");
        System.out.print("Masukkan nama mahasiswa: ");
        String nama = input.nextLine();
        System.out.print("Masukkan NIM: ");
        String NIM = input.nextLine();

        do {
            System.out.print("\nMasukkan nama mata kuliah: ");
            String matkul = input.nextLine();

            System.out.print("Masukkan nilai akhir (0 sampai 100): ");
            double nilai = input.nextDouble();
            input.nextLine(); // membersihkan buffer

            String huruf, kualifikasi;
            double mutu;

            // === LOGIKA PENILAIAN SESUAI TABEL ===
            if (nilai > 100 || nilai < 0) {
                System.out.println("X Nilai tidak valid! Harus antara 0–100.");
                continue; // lanjut ke iterasi berikutnya
            } else if (nilai > 80 && nilai <= 100) {
                huruf = "A";
                mutu = 4.0;
                kualifikasi = "Sangat Baik";
            } else if (nilai > 73 && nilai <= 80) {
                huruf = "B+";
                mutu = 3.5;
                kualifikasi = "Lebih dari Baik";
            } else if (nilai > 65 && nilai <= 73) {
                huruf = "B";
                mutu = 3.0;
                kualifikasi = "Baik";
            } else if (nilai > 60 && nilai <= 65) {
                huruf = "C+";
                mutu = 2.5;
                kualifikasi = "Lebih dari Cukup";
            } else if (nilai > 50 && nilai <= 60) {
                huruf = "C";
                mutu = 2.0;
                kualifikasi = "Cukup";
            } else if (nilai > 39 && nilai <= 50) {
                huruf = "D";
                mutu = 1.0;
                kualifikasi = "Kurang";
            } else {
                huruf = "E";
                mutu = 0.0;
                kualifikasi = "Gagal";
            }

            // === OUTPUT HASIL PER MATA KULIAH ===
            System.out.println("\n=== Hasil Evaluasi Mata Kuliah ===");
            System.out.println("Nama Mahasiswa  : " + nama);
            System.out.println("NIM             : " + NIM);
            System.out.println("Mata Kuliah     : " + matkul);
            System.out.println("Nilai Akhir     : " + nilai);
            System.out.println("Nilai Huruf     : " + huruf);
            System.out.println("Nilai Mutu      : " + mutu);
            System.out.println("Kualifikasi     : " + kualifikasi);
            System.out.println("Status          : " + (nilai >= 60 ? "LULUS" : "TIDAK LULUS"));

            // === TANYA APAKAH INGIN MENGINPUT LAGI ===
            System.out.print("\nApakah ingin menambahkan mata kuliah lain? (ya/tidak): ");
            ulangi = input.nextLine();

        } while (ulangi.equalsIgnoreCase("YA"));

        System.out.println("\nTerima kasih! Penilaian selesai");
        input.close();
    }
}
