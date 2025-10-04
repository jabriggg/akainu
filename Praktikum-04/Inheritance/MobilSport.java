
package inheritance;

public class MobilSport extends Mobil {
    int topSpeed;

    public MobilSport(String merk, String jenis, int topSpeed) {
        super(merk, jenis);
        this.topSpeed = topSpeed;
    }

    @Override
    public void info() {
        System.out.println("Mobil Sport " + merk + " dengan top speed " + topSpeed + " km/jam");
    }
}
