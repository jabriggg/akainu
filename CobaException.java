public class CobaException {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int hasil = a / b; // Error: pembagian dengan nol
            System.out.println("Hasil: " + hasil);
        } catch (ArithmeticException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        } finally {
            System.out.println("Blok finally selalu dijalankan.");
        }
    }
}
