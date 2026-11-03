public class Manager extends Pegawai {
    private double tunjanganJabatan;

    // Pastikan baris ini lengkap, jangan sampai terpotong di ujungnya
    public Manager(String nama, String nip, double gajiPokok, double tunjanganJabatan) {
        super(nama, nip, gajiPokok); // panggil constructor Pegawai
        this.tunjanganJabatan = tunjanganJabatan;
    }

    public void tampilkanRingkasan() {
        System.out.println("Manager: " + nama);
    }
}
