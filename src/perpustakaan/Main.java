
package perpustakaan;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- APLIKASI PEMINJAMAN BUKU ---");
        
        System.out.print("Masukkan NIM Mahasiswa  : ");
        String nim = scanner.nextLine();
        
        System.out.print("Masukkan Nama Mahasiswa : ");
        String nama = scanner.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        String lagi;
        do {
            System.out.println("\nInput Data Buku:");
            System.out.print("No ISBN : ");
            String isbn = scanner.nextLine();
            
            System.out.print("Judul   : ");
            String judul = scanner.nextLine();

            Buku bukuBaru = new Buku(isbn, judul);

            mhs.pinjam(bukuBaru);

            System.out.print("Tambah buku lagi? (y/n): ");
            lagi = scanner.nextLine();

        } while (lagi.equalsIgnoreCase("y"));

        System.out.println("\n\nOutput:");
        mhs.tampilkanData();
        
        scanner.close();
    }
}