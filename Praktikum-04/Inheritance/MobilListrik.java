
package inheritance;

public class MobilListrik extends Mobil implements Elektrik {
    public MobilListrik(String merk, String jenis) {
        super(merk, jenis);
    }

    @Override
    public void charge() {
        System.out.println("Mobil listrik " + merk + " sedang di-charge...");
    }

    @Override
    public void info() {
        System.out.println("Mobil listrik merk: " + merk + ", jenis: " + jenis);
    }
}
