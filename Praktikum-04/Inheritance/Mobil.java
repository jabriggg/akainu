
package inheritance;

public class Mobil extends Kendaraan {
    String jenis;

    public Mobil(String merk, String jenis) {
        super(merk);
        this.jenis = jenis;
    }

    @Override
    public void info() {
        System.out.println("Mobil merk: " + merk + ", jenis: " + jenis);
    }
}
