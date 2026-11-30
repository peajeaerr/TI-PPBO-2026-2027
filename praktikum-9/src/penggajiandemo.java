public class penggajiandemo {
    public static void main(String[] args) {
        pegawai[] daftarpegawai = {
                new manager("budi", "M001", 3000000, 1000000),
                new staff("siti", "S001", 2000000, 500000),
                new staff("andi", "S002", 2000000,300000),
                new direktur("syifa", "D001", 9000000, 500000, 500000)
        };

        double totalgaji = 0;
        for (pegawai pg : daftarpegawai) {
            double gaji = pg.hitunggaji(); //versi sesuai jenis
            System.out.println(pg.nama + ": " + gaji);
            totalgaji += gaji;
        }

        System.out.println("total gaji: " + totalgaji);
    }
}
