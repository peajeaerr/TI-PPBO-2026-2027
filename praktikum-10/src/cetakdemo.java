public class cetakdemo {
    public static void main(String[] args) {

        //membuat array bertipe interface cetak
        cetak[] daftar = {
                new laporan(),
                new struk()
        };

        //memanggil method cetak dari setiap object
        for (cetak c : daftar) {
            c.cetak();
        }
    }
}
