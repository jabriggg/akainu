
package inheritance;

public class MainInheritance {
    public static void main(String[] args) {
        Kendaraan k = new Kendaraan("Yamaha");
        Mobil m = new Mobil("Toyota", "SUV");
        MobilSport ms = new MobilSport("Ferrari", "Coupe", 320);
        Motor mo = new Motor("Honda", 150);
        MobilListrik ml = new MobilListrik("Tesla", "Sedan");

        k.info();
        m.info();
        ms.info();
        mo.info();
        ml.info();
        ml.charge();
    }
}
