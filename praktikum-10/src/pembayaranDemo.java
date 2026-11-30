import java.util.Scanner;

public class pembayaranDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //memasukkan nominal belanja
        System.out.print("masukkan nominal belanja: ");
        double jumlah = input.nextDouble();

        //membuat array berisi 4 metode pembayaran
        metodepembayaran[] daftar = {
                new tunai(),
                new kartukredit(),
                new ewallet(),
                new tunai()
        };

        double totalterkecil = Double.MAX_VALUE;
        String metodeterbaik = "";

        //memproses setiap metode pembayaran
        for (metodepembayaran m : daftar) {
            System.out.println("\n===================");

            //menampilkan informasi pembayaran
            m.prosespembayaran(jumlah);
            double cashback = 0;

            //memeriksa apakah metode memiliki cashback
            if (m instanceof bisacashback) {
                bisacashback cb = (bisacashback) m;
                cashback = cb.hitungcashback(jumlah);

                System.out.printf("cashback: %.0f%n", cashback);
            }

            //menghitung total bersih setelah cashback
            double totalbersih = jumlah + m.hitungbiayaadmin(jumlah) - cashback;
            System.out.printf("Total Bersih: %.0f%n", totalbersih);

            // Mencari total bersih paling kecil
            if (totalbersih < totalterkecil) {
                totalterkecil = totalbersih;
                metodeterbaik = m.namametode;
            }
        }
        System.out.println("\n===================");
        System.out.println("METODE PEMBAYARAN TERBAIK");
        System.out.println("Metode: " + metodeterbaik);
        System.out.printf("Total Bersih: %.0f%n", totalterkecil);

        input.close();
    }
}
