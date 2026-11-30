public class sepeda extends kendaraan {

    public sepeda(String merek) {
        super(merek);
    }

    @Override
    public double hitungbiayasewa(int hari) {
        return hari * 25000;
    }
}
