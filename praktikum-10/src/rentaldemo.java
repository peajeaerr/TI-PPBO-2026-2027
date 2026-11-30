public class rentaldemo {
    public static void main(String[] args) {
        //membuat array berisi berbagai kendaraan
        kendaraan[] daftar = {
                new mobil("avanza"),
                new motor("trail KLX"),
                new mobil("xenia"),
                new sepeda("polygon"),
                new jeep("jeep rubicon")
        };

        int hari = 5;
        double total = 0;

        //menghitung biaya sewa setiap kendaraan
        for (kendaraan k : daftar) {
            double biaya = k.hitungbiayasewa(hari);
            System.out.println(k.merek + ": " + biaya);

            total += biaya;

            //memeriksa kendaraan yang bisa offroad
            if (k instanceof bisaoffroad) {
                ((bisaoffroad) k).jelajahoffroad();
            }
        }

        //menampilkan total biaya sewa
        System.out.println("Total sewa " + hari + " hari: " + total);
    }
}
