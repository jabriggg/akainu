public class Kalkulator {
    // Method overloading: parameter berbeda
    public int tambah(int a, int b) {
        return a + b;
    }

    public double tambah(double a, double b, double c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Kalkulator k = new Kalkulator();
        System.out.println("Hasil 1: " + k.tambah(5, 10));
        System.out.println("Hasil 2: " + k.tambah(2.5, 3.0, 4.5));
    }
}
