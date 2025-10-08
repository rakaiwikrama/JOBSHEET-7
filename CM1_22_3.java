import java.util.Scanner;

public class CM1_22_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEM PENENTUAN KELULUSAN MAHASISWA ===");

        // UNTUK INPUT NILAI MATAKULIAH ALGORITMA DAN PEMROGRAMAN
        System.out.println("\n--- Algoritma dan Pemrograman ---");
        System.out.print("Nilai UTS: ");
        double utsAlgoritma = sc.nextDouble();
        System.out.print("Nilai UAS: ");
        double uasAlgoritma = sc.nextDouble();
        System.out.print("Nilai Tugas: ");
        double tugasAlgoritma = sc.nextDouble();

        double nilaiAkhirAlgoritma = (utsAlgoritma * 0.30) + (uasAlgoritma * 0.40) + (tugasAlgoritma * 0.30); //ACUAN NILAI AKHIR ALGO DENGAN BOBOT MASING2

        String hurufAlgoritma = "";
        double setaraAlgoritma = 0;
        String kualifikasiAlgoritma = "";

        if (nilaiAkhirAlgoritma > 80 && nilaiAkhirAlgoritma <= 100) {
            hurufAlgoritma = "A"; setaraAlgoritma = 4; kualifikasiAlgoritma = "Sangat Baik";
        } else if (nilaiAkhirAlgoritma > 73 && nilaiAkhirAlgoritma <= 80) {
            hurufAlgoritma = "B+"; setaraAlgoritma = 3.5; kualifikasiAlgoritma = "Lebih dari Baik";
        } else if (nilaiAkhirAlgoritma > 65 && nilaiAkhirAlgoritma <= 73) {
            hurufAlgoritma = "B"; setaraAlgoritma = 3; kualifikasiAlgoritma = "Baik";
        } else if (nilaiAkhirAlgoritma > 60 && nilaiAkhirAlgoritma <= 65) {
            hurufAlgoritma = "C+"; setaraAlgoritma = 2.5; kualifikasiAlgoritma = "Lebih dari Cukup";
        } else if (nilaiAkhirAlgoritma > 50 && nilaiAkhirAlgoritma <= 60) {
            hurufAlgoritma = "C"; setaraAlgoritma = 2; kualifikasiAlgoritma = "Cukup";
        } else if (nilaiAkhirAlgoritma > 39 && nilaiAkhirAlgoritma <= 50) {
            hurufAlgoritma = "D"; setaraAlgoritma = 1; kualifikasiAlgoritma = "Kurang";
        } else {
            hurufAlgoritma = "E"; setaraAlgoritma = 0; kualifikasiAlgoritma = "Gagal";
        }

        String statusAlgoritma = (nilaiAkhirAlgoritma >= 60) ? "LULUS" : "TIDAK LULUS";

        // Input nilai untuk mata kuliah Struktur Data
        System.out.println("\n--- Struktur Data ---");
        System.out.print("Nilai UTS: ");
        double utsStruktur = sc.nextDouble();
        System.out.print("Nilai UAS: ");
        double uasStruktur = sc.nextDouble();
        System.out.print("Nilai Tugas: ");
        double tugasStruktur = sc.nextDouble();

        double nilaiAkhirStruktur = (utsStruktur * 0.30) + (uasStruktur * 0.40) + (tugasStruktur * 0.30);

        String hurufStruktur = "";
        double setaraStruktur = 0;
        String kualifikasiStruktur = "";

        if (nilaiAkhirStruktur > 80 && nilaiAkhirStruktur <= 100) {
            hurufStruktur = "A"; setaraStruktur = 4; kualifikasiStruktur = "Sangat Baik";
        } else if (nilaiAkhirStruktur > 73 && nilaiAkhirStruktur <= 80) {
            hurufStruktur = "B+"; setaraStruktur = 3.5; kualifikasiStruktur = "Lebih dari Baik";
        } else if (nilaiAkhirStruktur > 65 && nilaiAkhirStruktur <= 73) {
            hurufStruktur = "B"; setaraStruktur = 3; kualifikasiStruktur = "Baik";
        } else if (nilaiAkhirStruktur > 60 && nilaiAkhirStruktur <= 65) {
            hurufStruktur = "C+"; setaraStruktur = 2.5; kualifikasiStruktur = "Lebih dari Cukup";
        } else if (nilaiAkhirStruktur > 50 && nilaiAkhirStruktur <= 60) {
            hurufStruktur = "C"; setaraStruktur = 2; kualifikasiStruktur = "Cukup";
        } else if (nilaiAkhirStruktur > 39 && nilaiAkhirStruktur <= 50) {
            hurufStruktur = "D"; setaraStruktur = 1; kualifikasiStruktur = "Kurang";
        } else {
            hurufStruktur = "E"; setaraStruktur = 0; kualifikasiStruktur = "Gagal";
        }

        String statusStruktur = (nilaiAkhirStruktur >= 60) ? "LULUS" : "TIDAK LULUS";

        // Output hasil penilaian
        System.out.println("\n=== HASIL PENILAIAN ===");

        System.out.println("\nMata Kuliah: Algoritma dan Pemrograman");
        System.out.println("Nilai Akhir   : " + nilaiAkhirAlgoritma);
        System.out.println("Nilai Huruf   : " + hurufAlgoritma);
        System.out.println("Nilai Setara  : " + setaraAlgoritma);
        System.out.println("Kualifikasi   : " + kualifikasiAlgoritma);
        System.out.println("Status        : " + statusAlgoritma);

        System.out.println("\nMata Kuliah: Struktur Data");
        System.out.println("Nilai Akhir   : " + nilaiAkhirStruktur);
        System.out.println("Nilai Huruf   : " + hurufStruktur);
        System.out.println("Nilai Setara  : " + setaraStruktur);
        System.out.println("Kualifikasi   : " + kualifikasiStruktur);
        System.out.println("Status        : " + statusStruktur);

        sc.close();
    }
}
