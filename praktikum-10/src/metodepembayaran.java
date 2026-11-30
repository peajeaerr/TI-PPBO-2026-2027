public abstract class metodepembayaran {
    protected String namametode;
    public metodepembayaran(String namametode) {
        this.namametode = namametode;
    } //class abstract sebagai induk metode pembayaran

    //method abstract untuk menghitung biaya admin
    public abstract double hitungbiayaadmin(double jumlah);

    //method untuk menampilkan proses pembayaran
    public void prosespembayaran(double jumlah) {
        double admin = hitungbiayaadmin(jumlah);
        double total = jumlah + admin;

        System.out.println("metode: " + namametode);
        System.out.printf("jumlah belanja: %.0f%n", jumlah);
        System.out.printf("biaya admin: %.0f%n", admin);
        System.out.printf("total pembayaran: %.0f%n", total);
    }
}
