public class elang extends hewan implements bisaterbang {
    public elang(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(nama + ": kriiiik!");
    }

    @Override
    public void terbang() {
        System.out.println(nama + " terbang tinggi diangkasa");
    }
}
