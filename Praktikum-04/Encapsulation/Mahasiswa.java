// File: Mahasiswa.java
package Encapsulation;

public class Mahasiswa {
    // Access modifier private
    private String nama;
    private int umur;

    // Constructor
    public Mahasiswa(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    // Getter (mengambil nilai)
    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    // Setter (mengubah nilai)
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setUmur(int umur) {
        if (umur > 0) {
            this.umur = umur;
        } else {
            System.out.println("Umur tidak valid!");
        }
    }

    // Non-access modifier static
    public static void infoKelas() {
        System.out.println("Kelas Mahasiswa menggunakan prinsip Encapsulation.");
    }
}
