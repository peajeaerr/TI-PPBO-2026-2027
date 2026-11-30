public class Latihan2 {
    public static void main(String[] args) {
        // Membuat objek Mobil (menggunakan constructor dari Latihan 3)
        Mobil mobilSaya = new Mobil("BMW", 300, 2);

        // Menampilkan info mobil dengan memanggil method yang baru ditambahkan
        mobilSaya.tampilkanInfo();

        System.out.println(); // Baris kosong pembatas

        // Membuat objek Motor (tetap menggunakan constructor dari Latihan 3)
        Motor motorSaya = new Motor("Custom", 150, "Manual");

        // Menampilkan data Motor (tetap manual di main karena soal hanya meminta method di Mobil)
        System.out.println("--- Data Motor ---");
        System.out.println("Merek: " + motorSaya.merek);
        System.out.println("Kecepatan Maks: " + motorSaya.kecepatanMaks + " km/jam");
        System.out.println("Jenis Motor: " + motorSaya.jenisMotor);
    }
}