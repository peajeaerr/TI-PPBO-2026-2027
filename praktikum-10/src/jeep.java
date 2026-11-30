public class jeep extends kendaraan implements bisaoffroad {
    public jeep(String merek) {
        super(merek);
    }

    @Override
    public double hitungbiayasewa(int hari) {
        return hari * 500000;
    }

    @Override
    public void jelajahoffroad() {
        System.out.println(merek + " siap menjelajah offroad!");
    }
}
