public class hewandemo {
    public static void main(String[] args) {

        hewan[] daftar = {
                new kucing("milo"),
                new bebek("donal"),
                new elang("garuda"),
                new pinguin("ping")
        };

        for (hewan h : daftar) {
            h.bersuara();

            if (h instanceof bisaterbang) {
                bisaterbang bt = (bisaterbang) h;
                bt.terbang();
            }

            if (h instanceof bisaberenang) {
                ((bisaberenang) h).berenang();
            }
        }
    }
}