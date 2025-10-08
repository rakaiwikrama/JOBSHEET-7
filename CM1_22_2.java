import java.util.Scanner;

public class CM1_22_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT DATA MAHASISWA ===");
        System.out.print("Masukkan nama mahasiswa: ");
        String nama = input.nextLine();
        System.out.print("Masukkan NIM: ");
        String NIM = input.nextLine();

        double totalNilai = 0; //VARIABEL NILAI
        int jumlahMatkul = 2; //JUMLAH MATKUL UNTUK PUTERAN ITERASI
        boolean semuaLulus = true; //VARIABEL PENANDA STATUS KELULUSAN DENGAN NILAI DEFAULT TRUE

        for (int i = 1; i <= jumlahMatkul; i++) {  //LOOPING UNTUK ITERASI MATKUL
            System.out.println("\n--- Mata Kuliah ke-" + i + " ---");
            System.out.print("Masukkan nama mata kuliah: ");
            String matkul = input.nextLine();

            System.out.print("Masukkan nilai akhir (0-100): ");
            double nilai = input.nextDouble();
            input.nextLine(); 

            String huruf, kualifikasi;
            double mutu;
            if (nilai > 100 || nilai < 0) {
                System.out.println("Nilai tidak valid! Harus antara 0 sampai 100.");
                return;
            } else if (nilai > 80 && nilai <= 100) {
                huruf = "A"; mutu = 4.0; kualifikasi = "Sangat Baik";
            } else if (nilai > 73 && nilai <= 80) {
                huruf = "B+"; mutu = 3.5; kualifikasi = "Lebih dari Baik";
            } else if (nilai > 65 && nilai <= 73) {
                huruf = "B"; mutu = 3.0; kualifikasi = "Baik";
            } else if (nilai > 60 && nilai <= 65) {
                huruf = "C+"; mutu = 2.5; kualifikasi = "Lebih dari Cukup";
            } else if (nilai > 50 && nilai <= 60) {
                huruf = "C"; mutu = 2.0; kualifikasi = "Cukup";
            } else if (nilai > 39 && nilai <= 50) {
                huruf = "D"; mutu = 1.0; kualifikasi = "Kurang";
            } else {
                huruf = "E"; mutu = 0.0; kualifikasi = "Gagal";
            }

            // tampilkan hasil per matkul
            System.out.println("\nHasil Penilaian Mata Kuliah ke-" + i);
            System.out.println("Mata Kuliah    : " + matkul);
            System.out.println("Nilai Akhir    : " + nilai);
            System.out.println("Nilai Huruf    : " + huruf);
            System.out.println("Nilai Mutu     : " + mutu);
            System.out.println("Kualifikasi    : " + kualifikasi);
            System.out.println("Status         : " + (nilai >= 60 ? "LULUS" : "TIDAK LULUS"));

            // cek status kelulusan matkul
            if (nilai < 60) {
                semuaLulus = false;
            }

            totalNilai += nilai;
        }

        double rataRata = totalNilai / jumlahMatkul;

        // ========== NESTED IF UNTUK STATUS SEMESTER ==========
        System.out.println("\n=== HASIL SEMESTER ===");
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("NIM            : " + NIM);
        System.out.println("Rata-rata Nilai Akhir : " + rataRata);

        if (semuaLulus) { // semua matkul lulus
            if (rataRata >= 70) {
                System.out.println("Status Semester : LULUS");
            } else {
                System.out.println("Status Semester : TIDAK LULUS (rata-rata < 70)");
            }
        } else {
            System.out.println("Status Semester : TIDAK LULUS (ada matkul tidak lulus)");
        }

        input.close();
    }
}
