public class pegawaiDemo {
    public static void main(String[] args) {
        manager m1 = new manager("andi", "M001", 8000000, 2000000);
        staff s1 = new staff("budi", "S001", 4000000, 1000000);

        System.out.println("=== DATA MANAGER ===");
        m1.tampilkanData();
        m1.tampilkanRingkasan();
        System.out.println("Tunjangan Jabatan: " + m1.getTunjanganJabatan());

        System.out.println("\n=== DATA STAFF ===");
        s1.tampilkanData();
        System.out.println("Tunjangan kinerja: " + s1.getTunjangankinerja());
    }
}
