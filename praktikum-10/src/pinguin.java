public class pinguin extends hewan implements bisaberenang {

    public pinguin(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(nama + ": auuk auuk!");
    }

    @Override
    public void berenang() {
        System.out.println(nama + " berenang di laut");
    }
}