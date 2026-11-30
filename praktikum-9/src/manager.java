public class manager extends pegawai {
    private double tunjanganJabatan;

    public manager(String nama, String nip, double gajipokok, double tunjanganJabatan) {
        super(nama, nip, gajipokok); //panggil construktor pegawai
        this.tunjanganJabatan = tunjanganJabatan;
    }

    //getter untuk mengambil tunjangan jabatan
    public double getTunjanganJabatan() {
        return tunjanganJabatan;
    }
    public void tampilkanRingkasan() {
        System.out.println("Manager: " + nama); //ERROR jika private
    }

    @Override
    public double hitunggaji() {
        return gajipokok + tunjanganJabatan;
    }
}
