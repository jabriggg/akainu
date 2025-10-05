class Hewan {
    public void bersuara() {
        System.out.println("Hewan bersuara...");
    }
}

class Kucing extends Hewan {
    @Override
    public void bersuara() {
        System.out.println("Meong!");
    }
}

class Anjing extends Hewan {
    @Override
    public void bersuara() {
        System.out.println("Guk!");
    }
}

public class DemoPolymorphism {
    public static void main(String[] args) {
        Hewan h1 = new Kucing();
        Hewan h2 = new Anjing();

        h1.bersuara();
        h2.bersuara();
    }
}
