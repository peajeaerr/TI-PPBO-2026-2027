public abstract class kendaraan {
    protected String merek;

    public kendaraan(String merek) {
        this.merek = merek;
    }

    public abstract double hitungbiayasewa(int hari);
}
