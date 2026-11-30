public class mobil extends kendaraan{
    int jumlahPintu;

    public mobil(String merek, int kecepatanMaks, int jumlahPintu) {
        super(merek, kecepatanMaks);
        this.jumlahPintu = jumlahPintu;
    }

    public void tampilkanInfo() {
        System.out.println("merek: " + merek );
        System.out.println("kecepatan maksimal: " + kecepatanMaks);
    }
}
