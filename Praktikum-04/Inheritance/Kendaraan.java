
package inheritance;

public class Kendaraan {
    String merk;

    public Kendaraan(String merk) {
        this.merk = merk;
    }

    public void info() {
        System.out.println("Kendaraan merk: " + merk);
    }
}
