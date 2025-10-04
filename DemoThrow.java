public class DemoThrow {
    static void cekUmur(int umur) throws Exception {
        if (umur < 18) {
            throw new Exception("Umur belum cukup!");
        } else {
            System.out.println("Akses diperbolehkan.");
        }
    }

    public static void main(String[] args) {
        try {
            cekUmur(16);
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}
