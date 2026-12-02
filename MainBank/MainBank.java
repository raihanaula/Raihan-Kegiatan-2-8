public class MainBank {
    public static void main(String[] args) {
        Rekening r1 = new Rekening("123", "Andi", 500000);
        Rekening r2 = new Rekening("456", "Budi", 100000);

        System.out.println("Saldo awal Andi: Rp " + r1.getSaldo());
        System.out.println("Saldo awal Budi: Rp " + r2.getSaldo());
        System.out.println("------------------------------------");

        // Skenario 1: Transfer normal
        try {
            r1.transfer(r2, 100000);
        } catch (SaldoTidakCukupException | RekeningTidakDitemukanException e) {
            System.out.println("Gagal: " + e.getMessage());
        }

        // Skenario 2: Transfer melebihi saldo
        try {
            r1.transfer(r2, 1000000); // saldo Andi hanya 400.000
        } catch (SaldoTidakCukupException e) {
            System.out.println("Gagal transfer: " + e.getMessage());
            System.out.println("   Anda mencoba transfer Rp " + e.getJumlah() +
                    ", saldo hanya Rp " + e.getSaldo());
        } catch (RekeningTidakDitemukanException e) {
            System.out.println("Gagal transfer: " + e.getMessage());
        }

        // Skenario 3: Transfer ke rekening null
        try {
            r2.transfer(null, 50000);
        } catch (SaldoTidakCukupException | RekeningTidakDitemukanException e) {
            System.out.println("Gagal transfer: " + e.getMessage());
        }

        System.out.println("------------------------------------");
        System.out.println("Saldo akhir Andi: Rp " + r1.getSaldo());
        System.out.println("Saldo akhir Budi: Rp " + r2.getSaldo());
    }
}