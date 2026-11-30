public class lingkaran extends bangundatar {
    private double jarijari;

    public lingkaran(double jarijari) {
        super("lingkaran");
        this.jarijari = jarijari;
    }

    @Override
    public double hitungluas() {
        return Math.PI * jarijari * jarijari;
    }

    @Override
    public double hitungkeliling() {
        return 2 * Math.PI * jarijari;
    }
}
