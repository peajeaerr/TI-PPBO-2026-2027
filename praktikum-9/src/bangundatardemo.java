public class bangundatardemo {
    public static void main(String[] args) {

        bangundatar[] daftarbangun = {
                new lingkaran("lingkaran 1", 7),
                new persegi("persegi 1", 5),
                new persegipanjang("persegi panjang 1", 8, 4),
                new lingkaran("lingkaran 2", 3),
                new persegipanjang("persegi panjang 2", 10, 6)
        };

        double totalluas = 0;
        double luasTerbesar = 0;
        String namaTerbesar = "";

        for (bangundatar bd : daftarbangun) {
            bd.tampilkaninfo();
            double luas = bd.hitungluas();
            totalluas += luas;

            if (luas > luasTerbesar) {
                luasTerbesar = luas;
                namaTerbesar = bd.namabangun;
            }
        }

        System.out.println("total luas seluruh bangun: " + totalluas);
        System.out.println("bangun dengan luas terbesar: " + namaTerbesar);
        System.out.println("luas terbesar: " + luasTerbesar);
    }
}
