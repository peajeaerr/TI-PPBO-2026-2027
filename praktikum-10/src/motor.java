public class motor extends kendaraan implements bisaoffroad {
    public motor(String merek) {
        super(merek);
    }

    @Override
    public double hitungbiayasewa(int hari) {
        return hari * 100000;
    }

    @Override
    public void jelajahoffroad() {
        System.out.println(merek + " siap menjelajah offroad!");
    }
}
