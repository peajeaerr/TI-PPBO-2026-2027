public class mobil extends kendaraan {
    public mobil(String merek) {
        super(merek);
    }

    @Override
    public double hitungbiayasewa(int hari) {
        return hari * 300000;
    }
}
