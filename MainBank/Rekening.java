public class Rekening {
    private String nomor;
    private String pemilik;
    private double saldo;

    public Rekening(String nomor, String pemilik, double saldoAwal) {
        this.nomor = nomor;
        this.pemilik = pemilik;
        this.saldo = saldoAwal;
    }

    public String getNomor() { return nomor; }
    public String getPemilik() { return pemilik; }
    public double getSaldo() { return saldo; }

    public void setor(double jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah setor harus > 0");
        }
        saldo += jumlah;
    }

    // Method transfer melempar DUA jenis checked exception
    public void transfer(Rekening tujuan, double jumlah)
            throws SaldoTidakCukupException, RekeningTidakDitemukanException
    {
        if (tujuan == null) {
            throw new RekeningTidakDitemukanException("null");
        }
        if (jumlah > saldo) {
            throw new SaldoTidakCukupException(
                "Saldo tidak cukup untuk transfer Rp " + jumlah,
                jumlah, saldo
            );
        }
        this.saldo -= jumlah;
        tujuan.saldo += jumlah;
        System.out.println("Transfer Rp " + jumlah + " dari " + this.nomor +
                " ke " + tujuan.nomor + " BERHASIL.");
    }
}