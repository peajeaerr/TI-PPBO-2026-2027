public class Direktur extends manager {
    private double tunjangansaham;

    public Direktur(String nama, String nip, double gajipokok, double tunjanganjabatan, double tunjangansaham) {
        super(nama, nip, gajipokok, tunjanganjabatan);
        this.tunjangansaham = tunjangansaham;
    }

    public double gettunjangansaham() {
        return tunjangansaham;
    }
}
