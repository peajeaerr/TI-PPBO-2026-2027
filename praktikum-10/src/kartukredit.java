public class kartukredit extends metodepembayaran
        implements bisacashback {
    public kartukredit() {
        super("kartu kredit");
    }

    @Override
    public double hitungbiayaadmin(double jumlah) {
        return jumlah * 0.02;
    }

    @Override
    public double hitungcashback(double jumlah) {
        return jumlah * 0.01;
    }
}
