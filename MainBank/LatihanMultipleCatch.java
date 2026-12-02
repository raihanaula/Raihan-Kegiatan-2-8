import java.util.Scanner;

public class LatihanMultipleCatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan sebuah angka: ");
        String input = sc.nextLine();

        try {
            // Bisa melempar NumberFormatException
            int angka = Integer.parseInt(input);

            // Bisa melempar ArithmeticException
            int hasil = 100 / angka;

            // Bisa melempar ArrayIndexOutOfBoundsException
            int[] arr = new int[5];
            arr[angka] = 99;

            System.out.println("Hasil: " + hasil);
        } catch (NumberFormatException e) {
            System.out.println("Input bukan angka valid! (" + e.getMessage() + ")");
        } catch (ArithmeticException e) {
            System.out.println("Error aritmatika: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Indeks array di luar batas: " + e.getMessage());
        } finally {
            // SELALU dijalankan, baik ada exception maupun tidak
            System.out.println(">> Blok finally dijalankan. Scanner ditutup.");
            sc.close();
        }
    }
}