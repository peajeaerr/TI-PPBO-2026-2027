public class direktur extends manager {
    private double tunjangansaham;

    public direktur(String nama, String nip, double gajipokok, double tunjanganjabatan, double tunjangansaham) {
        super(nama, nip, gajipokok, tunjanganjabatan);
        this.tunjangansaham = tunjangansaham;
    }

    @Override
    public double hitunggaji() {
        return super.hitunggaji() + tunjangansaham;
    }
}
