import java.util.Scanner;

public class CM1_22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // SCANNER UNTUK INPUT DATA
        double uts, uas, tugas; // VARIABEL UNTUK MENAMPUNG NILAI UTS, UAS, TUGAS
        double nilaiAlgoritma, nilaiStruktur; // VARIABEL UNTUK MENAMPUNG NILAI AKHIR
        String statusAlgoritma, statusStruktur; // VARIABEL UNTUK MENAMPUNG STATUS KELULUSAN

        // INPUT DATA 
        System.out.println("=== PROGRAM PENILAIAN MATA KULIAH ===");
        System.out.print("Masukkan Nama Mahasiswa: ");
        String nama = sc.nextLine();
        System.out.print("Masukkan NIM: ");
        String nim = sc.nextLine();


        System.out.println("\n=== INPUT NILAI ALGORITMA DAN PEMROGRAMAN ===");
        System.out.print("Nilai UTS: ");
        uts = sc.nextDouble();
        System.out.print("Nilai UAS: ");
        uas = sc.nextDouble();
        System.out.print("Nilai Tugas: ");
        tugas = sc.nextDouble();
        sc.nextLine(); 

        nilaiAlgoritma = (0.3 * uts) + (0.4 * uas) + (0.3 * tugas); //ACUAN NILAI AKHIR DENGAN BOBOT MASING2
        statusAlgoritma = (nilaiAlgoritma >= 60) ? "LULUS" : "TIDAK LULUS"; // STATUS KELULUSAN 

        // VALUASI NILAI HURUF ALGORITMA
        String hurufAlgoritma = ""; //NILAI DEFAULT VARIABEL HURUF ADLH KOSONG
        if (nilaiAlgoritma > 80 && nilaiAlgoritma <= 100) hurufAlgoritma = "A"; // JIKA NILAI LEBIH DARI 80 DAN KURANG SAMA DENGAN 100 MAKA HURUFNYA A
        else if (nilaiAlgoritma > 73) hurufAlgoritma = "B+"; // JIKA NILAI LEBIH DARI 73 MAKA HURUFNYA B+
        else if (nilaiAlgoritma > 65) hurufAlgoritma = "B"; // JIKA NILAI LEBIH DARI 65 MAKA HURUFNYA B
        else if (nilaiAlgoritma > 60) hurufAlgoritma = "C+"; // JIKA NILAI LEBIH DARI 60 MAKA HURUFNYA C+
        else if (nilaiAlgoritma > 50) hurufAlgoritma = "C"; // JIKA NILAI LEBIH DARI 50 MAKA HURUFNYA C
        else if (nilaiAlgoritma > 39) hurufAlgoritma = "D"; // JIKA NILAI LEBIH DARI 39 MAKA HURUFNYA D
        else hurufAlgoritma = "E"; // JIKA NILAI LEBIH KECIL SAMA DENGAN 39 MAKA HURUFNYA E

        // INPUT NILAI STRUKTUR DATA
        System.out.println("\n=== INPUT NILAI STRUKTUR DATA ===");
        System.out.print("Nilai UTS: ");
        uts = sc.nextDouble();
        System.out.print("Nilai UAS: ");
        uas = sc.nextDouble();
        System.out.print("Nilai Tugas: ");
        tugas = sc.nextDouble();
        sc.nextLine(); 


        nilaiStruktur = (0.3 * uts) + (0.4 * uas) + (0.3 * tugas); //ACUAN NILAI AKHIR DENGAN BOBOT MASING2
        statusStruktur = (nilaiStruktur >= 60) ? "LULUS" : "TIDAK LULUS";

        // VALUASI NILAI HURUF STRUKTUR DATA
        String hurufStruktur = ""; // NILAI AWAL HURUF STRUKTUR DATA
        if (nilaiStruktur > 80 && nilaiStruktur <= 100) hurufStruktur = "A"; // JIKA NILAI LEBIH DARI 80 DAN KURANG SAMA DENGAN 100 MAKA HURUFNYA A
        else if (nilaiStruktur > 73) hurufStruktur = "B+"; // JIKA NILAI LEBIH DARI 73 MAKA HURUFNYA B+
        else if (nilaiStruktur > 65) hurufStruktur = "B"; // JIKA NILAI LEBIH DARI 65 MAKA HURUFNYA B
        else if (nilaiStruktur > 60) hurufStruktur = "C+"; // JIKA NILAI LEBIH DARI 60 MAKA HURUFNYA C+
        else if (nilaiStruktur > 50) hurufStruktur = "C"; // JIKA NILAI LEBIH DARI 50 MAKA HURUFNYA C
        else if (nilaiStruktur > 39) hurufStruktur = "D";  // JIKA NILAI LEBIH DARI 39 MAKA HURUFNYA D
        else hurufStruktur = "E"; // JIKA NILAI LEBIH KECIL SAMA DENGAN 39 MAKA HURUFNYA E

        // HASIL PENILAIAN
        System.out.println("\n=== HASIL PENILAIAN ===");
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("NIM            : " + nim);
        System.out.println("\nAlgoritma dan Pemrograman: " + (int)nilaiAlgoritma + " (" + hurufAlgoritma + ") - " + statusAlgoritma);
        System.out.println("Struktur Data: " + (int)nilaiStruktur + " (" + hurufStruktur + ") - " + statusStruktur);

        System.out.println("\n=== STATUS KELULUSAN SEMESTER ===");
        if (statusAlgoritma.equals("LULUS") && statusStruktur.equals("LULUS")) {
            double rataRata = (nilaiAlgoritma + nilaiStruktur) / 2;
            if (rataRata >= 70) { //JIKA RATA RATA LEBIH DARI 70 LULUS
                System.out.println("Status Semester: LULUS");
            } else { //JIKA RATA RATA KURANG DARI 70 TIDAK LULUS
                System.out.println("Status Semester: TIDAK LULUS (Rata-rata < 70)");
            }
        } else { //JIKA SALAH SATU TIDAK LULUS
            System.out.println("Status Semester: TIDAK LULUS (Salah satu mata kuliah tidak lulus)");
        }
    }
}
