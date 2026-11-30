public class ewallet extends metodepembayaran
        implements bisacashback {

    public ewallet() {
        super("e-wallet");
    }

    @Override
    public double hitungbiayaadmin(double jumlah) {
        return 1000;
    }

    @Override
    public double hitungcashback(double jumlah) {
        double cashback = jumlah * 0.05;

        //cashback maksimal 20.000
        if (cashback > 20000) {
            cashback = 20000;
        }

        return cashback;
    }
}
