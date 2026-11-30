public class Latihan1 {
    public static void main(String[] args) {

        Kucing mpus = new Kucing();
        mpus.nama = "gatot";

        Anjing doggy = new Anjing();
        doggy.nama = "pirman";

        System.out.print(mpus.nama + " bersuara: ");
        mpus.bersuara();

        System.out.print(doggy.nama + " bersuara: ");
        doggy.bersuara();
    }
}