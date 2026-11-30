public class persegi extends bangundatar {
     private double sisi;

    public persegi(String namabangun, double sisi) {
        super(namabangun);
        this.sisi = sisi;
    }

    @Override
    public double hitungluas() {
        return sisi * sisi;
    }

    @Override
    public double hitungkeliling() {
        return 4 * sisi;
    }
}
