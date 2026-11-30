public abstract class bangundatar {
    protected String namabangun;

    public bangundatar(String namabangun) {
        this.namabangun = namabangun;
    }

    //abstract method: tanpa isi, wajib diisi subclass
    public abstract double hitungluas();
    public abstract double hitungkeliling();

    //method biasa: berisi kode, diwarisi apa adanya
    public void tampilkaninfo() {
        System.out.println("bangun   : " + namabangun);
        System.out.println("luas     : " + hitungluas());
        System.out.println("keliling : " + hitungkeliling());
    }
}