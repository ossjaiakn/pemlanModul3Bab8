package PraktikumPemlan.Modul3Bab8;

import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Pilih jenis makhluk:");
        System.out.println("1. Manusia");
        System.out.println("2. Hewan");
        System.out.print("Masukkan pilihan: ");
        int pilihan = input.nextInt();
        input.nextLine(); 

        if (pilihan == 1) {
            Manusia m = new Manusia();

            System.out.print("Masukkan nama: ");
            String nama = input.nextLine();

            System.out.print("Masukkan umur: ");
            int umur = input.nextInt();

            m.setNama(nama);
            m.setUmur(umur);

            System.out.println("\n=== Output Manusia ===");
            m.tampilkanNama();
            m.tampilkanUmur();
            m.makan();
            m.berjalan();
            m.bersuara();
            m.bersosialisasi();

        } else if (pilihan == 2) {
            Hewan h = new Hewan();

            System.out.println("\n=== Output Hewan ===");
            h.makan();
            h.berjalan();
            h.bersuara();
            h.bersosialisasi();

        } else {
            System.out.println("Pilihan tidak valid!");
        }

        input.close();
    }
}
