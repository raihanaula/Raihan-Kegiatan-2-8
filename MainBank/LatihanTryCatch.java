public class LatihanTryCatch {
    public static void main(String[] args) {
        // Contoh 1: ArithmeticException (pembagian dengan nol)
        try {
            int a = 10;
            int b = 0;
            int hasil = a / b; // baris ini melempar ArithmeticException
            System.out.println("Hasil: " + hasil); // tidak akan tercetak
        } catch (ArithmeticException e) {
            System.out.println("Terjadi ArithmeticException: " + e.getMessage());
        }

        // Contoh 2: ArrayIndexOutOfBoundsException
        try {
            int[] angka = {1, 2, 3};
            System.out.println(angka[5]); // indeks 5 tidak ada
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Terjadi ArrayIndexOutOfBounds: " + e.getMessage());
        }

        System.out.println("Program tetap berjalan sampai akhir.");
    }
}