public class motor extends kendaraan {
    String jenismotor;

    public motor (String merek, int kecepatanMaks, String jenismotor) {
        super(merek, kecepatanMaks);
        this.jenismotor = jenismotor;
    }
}
