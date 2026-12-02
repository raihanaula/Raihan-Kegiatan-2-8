public class SaldoTidakCukupException extends Exception {
    private final double jumlah;
    private final double saldo;

    public SaldoTidakCukupException(String pesan, double jumlah, double saldo) {
        super(pesan);
        this.jumlah = jumlah;
        this.saldo = saldo;
    }

    public double getJumlah() { return jumlah;}
    public double getSaldo() { return saldo;}
}