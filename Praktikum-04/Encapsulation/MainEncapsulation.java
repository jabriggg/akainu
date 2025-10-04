// File: MainEncapsulation.java
package Encapsulation;

public class MainEncapsulation {
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa("Rifky", 19);
        mhs.infoKelas();

        System.out.println("Nama: " + mhs.getNama());
        System.out.println("Umur: " + mhs.getUmur());

        mhs.setUmur(20);
        System.out.println("Umur setelah diubah: " + mhs.getUmur());
    }
}
