public class LatihanThrow {
    // throws menyatakan method ini bisa melempar exception
    public static int bagi(int a, int b) throws ArithmeticException {
        if (b == 0) {
            // throw melempar objek exception baru
            throw new ArithmeticException("Pembagi tidak boleh nol!");
        }
        return a / b;
    }

    // throws bisa juga menandai checked exception
    public static void cekUsia(int usia) throws IllegalArgumentException {
        if (usia < 0) {
            throw new IllegalArgumentException("Usia tidak boleh negatif: " + usia);
        }
        if (usia < 17) {
            throw new IllegalArgumentException("Belum cukup umur (minimal 17). Usia Anda: " + usia);
        }
        System.out.println("Usia valid: " + usia);
    }

    public static void main(String[] args) {
        try {
            System.out.println("5 / 2 = " + bagi(5, 2));
            System.out.println("5 / 0 = " + bagi(5, 0)); // melempar exception
        } catch (ArithmeticException e) {
            System.out.println("Ditangkap: " + e.getMessage());
        }

        try {
            cekUsia(15);
        } catch (IllegalArgumentException e) {
            System.out.println("Ditangkap: " + e.getMessage());
        }
    }
}