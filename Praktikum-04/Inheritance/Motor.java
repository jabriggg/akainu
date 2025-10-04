
package inheritance;

public class Motor extends Kendaraan {
    int cc;

    public Motor(String merk, int cc) {
        super(merk);
        this.cc = cc;
    }

    @Override
    public void info() {
        System.out.println("Motor merk: " + merk + ", kapasitas mesin: " + cc + "cc");
    }
}
