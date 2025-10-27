import java.util.ArrayList;

public class IntroToOOPPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Introduction to OOP
         */

        // ===== SEBELUM OOP: CARA PROSEDURAL =====
        System.out.println("=== SEBELUM OOP: CARA PROSEDURAL ===");

        // Data mahasiswa dengan variabel terpisah (cara lama)
        String namaMhs1 = "Theo";
        String nimMhs1 = "2481018";
        String jurusanMhs1 = "Teknik Informatika";
        double ipkMhs1 = 3.5;

        String namaMhs2 = "Thomas";
        String nimMhs2 = "2481011";
        String jurusanMhs2 = "Teknik Informatika";
        double ipkMhs2 = 3.6;

        String namaMhs3 = "Ardin";
        String nimMhs3 = "2481006";
        String jurusanMhs3 = "Teknik Informatika";
        double ipkMhs3 = 3.9;

        // Print semua data mahasiswa secara prosedural
        System.out.println("Mahasiswa 1: " + namaMhs1 + ", " + nimMhs1 + ", " + jurusanMhs1 + ", IPK: " + ipkMhs1);
        System.out.println("Mahasiswa 2: " + namaMhs2 + ", " + nimMhs2 + ", " + jurusanMhs2 + ", IPK: " + ipkMhs2);
        System.out.println("Mahasiswa 3: " + namaMhs3 + ", " + nimMhs3 + ", " + jurusanMhs3 + ", IPK: " + ipkMhs3);

        System.out.println("\n=== MASALAH DENGAN CARA PROSEDURAL ===");
        /*
         * 1. Sulit di-maintain — jika data banyak, kode akan membengkak.
         * 2. Tidak terstruktur — hubungan antar data (nama, nim, ipk) lepas tanpa kesatuan logis.
         * 3. Tidak reusable — tidak bisa membuat “tipe Mahasiswa” yang bisa digunakan ulang.
         */

        // ===== DENGAN OOP: CARA OBJECT-ORIENTED =====
        System.out.println("\n=== DENGAN OOP: CARA OBJECT-ORIENTED ===");

        Mahasiswa m1 = new Mahasiswa("Theo", "2481018", "Teknik Informatika", 3.5);
        Mahasiswa m2 = new Mahasiswa("Thomas", "2481011", "Teknik Informatika", 3.6);
        Mahasiswa m3 = new Mahasiswa("Ardin", "2481006", "Teknik Informatika", 3.9);

        m1.tampilkanInfo();
        m2.tampilkanInfo();
        m3.tampilkanInfo();

        // ===== ANALOGI DUNIA NYATA =====
        System.out.println("\n=== ANALOGI DUNIA NYATA ===");

        Buku b1 = new Buku("Pemrograman Java", "Deitel", "ISBN001", 2021, true);
        Buku b2 = new Buku("Struktur Data", "Rinaldi Munir", "ISBN002", 2019, true);
        Buku b3 = new Buku("Basis Data", "Kadir", "ISBN003", 2020, true);

        Perpustakaan perpustakaan = new Perpustakaan();
        perpustakaan.tambahBuku(b1);
        perpustakaan.tambahBuku(b2);
        perpustakaan.tambahBuku(b3);

        perpustakaan.daftarBuku();

        // Simulasi peminjaman buku
        m1.pinjamBuku(b1);
        m1.pinjamBuku(b2);
        perpustakaan.daftarBuku();

        // Mengembalikan buku
        m1.kembalikanBuku(b1);
        perpustakaan.daftarBuku();

        // ===== KEUNTUNGAN OOP =====
        System.out.println("\n=== KEUNTUNGAN OOP ===");
        /*
         * 1. Reusability — class dapat digunakan berulang kali.
         * 2. Mudah dimaintain — perubahan cukup di class, bukan di semua kode.
         * 3. Modularitas — setiap class punya tanggung jawab spesifik.
         * 4. Abstraksi — menyembunyikan detail implementasi.
         * 5. Lebih dekat dengan dunia nyata — representasi objek seperti manusia, buku, dll.
         */
    }
}

// ===== DEFINISI CLASS =====
class Mahasiswa {
    String nama;
    String nim;
    String jurusan;
    double ipk;
    ArrayList<Buku> bukuDipinjam = new ArrayList<>();

    Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    void tampilkanInfo() {
        System.out.println("Nama: " + nama + " | NIM: " + nim + " | Jurusan: " + jurusan + " | IPK: " + ipk +
                " | Lulus: " + (isLulus() ? "Ya" : "Tidak") + " | Predikat: " + getPredikat());
    }

    boolean isLulus() {
        return ipk >= 2.75;
    }

    String getPredikat() {
        if (ipk >= 3.75)
            return "Cumlaude";
        else if (ipk >= 3.0)
            return "Baik";
        else if (ipk >= 2.75)
            return "Cukup";
        else
            return "Perlu Perbaikan";
    }

    void pinjamBuku(Buku buku) {
        if (buku.isTersedia()) {
            buku.setTersedia(false);
            bukuDipinjam.add(buku);
            System.out.println(nama + " meminjam buku: " + buku.judul);
        } else {
            System.out.println("Maaf, buku " + buku.judul + " sedang tidak tersedia.");
        }
    }

    void kembalikanBuku(Buku buku) {
        if (bukuDipinjam.contains(buku)) {
            buku.setTersedia(true);
            bukuDipinjam.remove(buku);
            System.out.println(nama + " mengembalikan buku: " + buku.judul);
        } else {
            System.out.println("Buku ini tidak sedang dipinjam oleh " + nama);
        }
    }
}

class Buku {
    String judul;
    String penulis;
    String isbn;
    int tahunTerbit;
    boolean tersedia;

    Buku(String judul, String penulis, String isbn, int tahunTerbit, boolean tersedia) {
        this.judul = judul;
        this.penulis = penulis;
        this.isbn = isbn;
        this.tahunTerbit = tahunTerbit;
        this.tersedia = tersedia;
    }

    void tampilkanInfo() {
        System.out.println(judul + " oleh " + penulis + " (" + tahunTerbit + ") - " +
                (tersedia ? "Tersedia" : "Dipinjam"));
    }

    boolean isTersedia() {
        return tersedia;
    }

    void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }
}

class Perpustakaan {
    ArrayList<Buku> daftarBuku = new ArrayList<>();

    void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
    }

    void daftarBuku() {
        System.out.println("\nDaftar Buku di Perpustakaan:");
        for (Buku buku : daftarBuku) {
            buku.tampilkanInfo();
        }
    }
}