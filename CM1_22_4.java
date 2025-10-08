import java.util.Scanner;

public class CM1_22_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 

        System.out.println("=== PROGRAM PENILAIAN MATA KULIAH ===");
        System.out.print("Masukkan Nama Mahasiswa: ");
        String nama = sc.nextLine();
        System.out.print("Masukkan NIM: ");
        String nim = sc.nextLine();

        String ulangi = "YA"; 
        int jumlahMatkul = 0;                // menghitung jumlah mata kuliah
        double totalNilai = 0;               // untuk menghitung rata-rata akhir
        boolean semuaLulus = true;           // untuk cek apakah semua matkul lulus

        do {
            System.out.print("\nMasukkan Nama Mata Kuliah: ");
            String matkul = sc.nextLine();

            System.out.print("Masukan Nilai UTS: ");
            double uts = sc.nextDouble();
            System.out.print("Masukan Nilai UAS: ");
            double uas = sc.nextDouble();
            System.out.print("Masukan Nilai Tugas: ");
            double tugas = sc.nextDouble();
            sc.nextLine(); // clear buffer

            double nilaiAkhir = (uts * 0.30) + (uas * 0.40) + (tugas * 0.30); 

            String huruf = "";
            double mutu = 0;
            String kualifikasi = "";

            if (nilaiAkhir > 100 || nilaiAkhir < 0) { 
                System.out.println("X Nilai tidak valid! Harus antara 0 sampai 100.");
                continue;
            } else if (nilaiAkhir > 80 && nilaiAkhir <= 100) {
                huruf = "A"; mutu = 4; kualifikasi = "Sangat Baik";
            } else if (nilaiAkhir > 73 && nilaiAkhir <= 80) {
                huruf = "B+"; mutu = 3.5; kualifikasi = "Lebih dari Baik";
            } else if (nilaiAkhir > 65 && nilaiAkhir <= 73) {
                huruf = "B"; mutu = 3; kualifikasi = "Baik";
            } else if (nilaiAkhir > 60 && nilaiAkhir <= 65) {
                huruf = "C+"; mutu = 2.5; kualifikasi = "Lebih dari Cukup";
            } else if (nilaiAkhir > 50 && nilaiAkhir <= 60) {
                huruf = "C"; mutu = 2; kualifikasi = "Cukup";
            } else if (nilaiAkhir > 39 && nilaiAkhir <= 50) {
                huruf = "D"; mutu = 1; kualifikasi = "Kurang";
            } else {
                huruf = "E"; mutu = 0; kualifikasi = "Gagal";
            }

            String status = (nilaiAkhir >= 60) ? "LULUS" : "TIDAK LULUS"; 

            // Output hasil mata kuliah
            System.out.println("\n=== HASIL PENILAIAN ===");
            System.out.println("Nama Mahasiswa : " + nama);
            System.out.println("NIM            : " + nim);
            System.out.println("Mata Kuliah    : " + matkul);
            System.out.println("Nilai UTS      : " + (int) uts);
            System.out.println("Nilai UAS      : " + (int) uas);
            System.out.println("Nilai Tugas    : " + (int) tugas);
            System.out.println("Nilai Akhir    : " + (int) nilaiAkhir);
            System.out.println("Nilai Huruf    : " + huruf);
            System.out.println("Nilai Mutu     : " + mutu);
            System.out.println("Kualifikasi    : " + kualifikasi);
            System.out.println("Status         : " + status);

            // update total nilai & jumlah matkul
            totalNilai += nilaiAkhir;
            jumlahMatkul++;

            // cek apakah semua matkul lulus
            if (!status.equals("LULUS")) {
                semuaLulus = false;
            }

            // perulangan input mata kuliah
            System.out.print("\nApakah ingin menambahkan mata kuliah lain? (ya/tidak): ");
            ulangi = sc.nextLine();

        } while (ulangi.equalsIgnoreCase("ya"));

        // hitung rata-rata semua mata kuliah yang diinput
        double rataRata = totalNilai / jumlahMatkul;

        // === NESTED IF UNTUK STATUS SEMESTER ===
        System.out.println("\n=== STATUS KELULUSAN SEMESTER ===");
        if (semuaLulus) {
            if (rataRata >= 70) {
                System.out.println("Status Semester: LULUS");
            } else {
                System.out.println("Status Semester: TIDAK LULUS (Rata-rata < 70)");
            }
        } else {
            System.out.println("Status Semester: TIDAK LULUS (Ada mata kuliah yang tidak lulus)");
        }

        System.out.println("\nTerima kasih! Penilaian selesai.");
        sc.close();
    }
}
