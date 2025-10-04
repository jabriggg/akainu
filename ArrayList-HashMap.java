import java.util.ArrayList;
import java.util.HashMap;

public class KoleksiContoh {
    public static void main(String[] args) {
        // ArrayList
        ArrayList<String> daftarNama = new ArrayList<>();
        daftarNama.add("Rifky");
        daftarNama.add("Andi");
        daftarNama.add("Budi");

        System.out.println("Daftar Nama: " + daftarNama);

        // HashMap
        HashMap<String, Integer> umur = new HashMap<>();
        umur.put("Rifky", 20);
        umur.put("Andi", 22);
        umur.put("Budi", 19);

        System.out.println("Umur Rifky: " + umur.get("Rifky"));
    }
}
