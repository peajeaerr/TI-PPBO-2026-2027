public class bangundemo {
    public static void main(String[] args) {
        // Percobaan membuat object langsung dari BangunDatar (akan error jika tidak dikomentari)
        // BangunDatar umum = new BangunDatar("Bangun Umum");

        bangundatar[] daftar = {
                new persegi(5),
                new persegipanjang(6, 4),
                new lingkaran(7)
        };

        for (bangundatar b : daftar) {
            b.tampilkaninfo();
            System.out.println("---");
        }
    }
}
