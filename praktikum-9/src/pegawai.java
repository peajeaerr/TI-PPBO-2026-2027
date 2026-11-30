public class pegawai {
    protected String nama;
    protected String nip;
    protected double gajipokok;

    public pegawai(String nama, String nip, double gajipokok) {
        this.nama = nama;
        this.nip = nip;

        if (gajipokok < 0) {
            System.out.println("Peringatan: gaji pokok tidak boleh negatif!");
            this.gajipokok = 0;
        } else {
            this.gajipokok = gajipokok;
        }
    }

    public void tampilkanData() {
        System.out.println("nama: " + nama);
        System.out.println("nip: " + nip);
        System.out.println("gaji pokok: " + gajipokok);
    }

    public double hitunggaji() {
        return gajipokok;
    }
}
