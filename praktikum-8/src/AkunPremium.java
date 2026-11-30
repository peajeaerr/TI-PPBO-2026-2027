public class akunpremium extends akun {
    private double batasKredit;

    public akunpremium (String username, double saldo, double batasKredit) {
        super(username, saldo);
        this.batasKredit = batasKredit;
    }

    public void cekLimit() {
        double totalLimit = saldo + batasKredit;
        System.out.println("total limit: " + totalLimit);
    }
}
