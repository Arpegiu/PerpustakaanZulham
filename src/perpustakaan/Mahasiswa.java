package perpustakaan;

import java.util.ArrayList;
import java.util.List;

public class Mahasiswa {
    private String nim;
    private String nama;
    private List<Buku> daftarBukuPinjaman;

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        // Inisialisasi list buku
        this.daftarBukuPinjaman = new ArrayList<>();
    }

    // Method untuk menambahkan buku (sesuai requirement)
    public void pinjam(Buku buku) {
        this.daftarBukuPinjaman.add(buku);
    }

    public void tampilkanData() {
        System.out.println("======================================================");
        System.out.println("Nim  : " + this.nim);
        System.out.println("Nama : " + this.nama);
        System.out.println("------------------------------------------------------------------------------------------");
        System.out.printf("| %-2s | %-25s | %-54s |\n", "No", "Isbn", "Judul");
        System.out.println("------------------------------------------------------------------------------------------");

        if (daftarBukuPinjaman.isEmpty()) {
            System.out.printf("| %-88s |\n", " Belum ada buku yang dipinjam");
        } else {
            for (int i = 0; i < daftarBukuPinjaman.size(); i++) {
                Buku b = daftarBukuPinjaman.get(i);
                // Menggunakan format string agar tabel rapi
                System.out.printf("| %-2d | %-25s | %-54s |\n", 
                    (i + 1), 
                    b.getIsbn(), 
                    b.getJudul());
            }
        }
        System.out.println("------------------------------------------------------------------------------------------");
    }
}
