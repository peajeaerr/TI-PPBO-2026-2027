public class lingkaran extends bangundatar {
    private double radius;

    public lingkaran(String namabangun, double radius) {
        super(namabangun);
        this.radius = radius;
    }

    @Override
    public double hitungluas() {
        return Math.PI * radius * radius;
    }

    @Override
    public double hitungkeliling() {
        return 2 * Math.PI * radius;
    }
}
