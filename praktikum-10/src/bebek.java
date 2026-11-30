public class bebek extends hewan
        implements bisaterbang, bisaberenang {

    public bebek(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(nama + ": kwek kwek!");
    }

    @Override
    public void terbang() {
        System.out.println(nama + " terbang rendah");
    }

    @Override
    public void berenang() {
        System.out.println(nama + " berenang di kolam");
    }
}
