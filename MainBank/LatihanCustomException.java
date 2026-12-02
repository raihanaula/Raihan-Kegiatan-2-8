import java.util.Scanner;

public class LatihanCustomException {
    // Tidak perlu 'throws' karena IllegalArgumentException adaalah unchecked exception
    public static void verifikasiPemilih(int usia) throws InvalidAgeException {
        if (usia < 17) {
            throw new IllegalArgumentException(
                "Usia " + usia + " belum cukup. Minimal 17 tahun untuk memilih."
            );
        }
        System.out.println("Pemilih dengan usia " + usia + " diperbolehkan memilih.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan usia Anda: ");
        try {
            int usia = Integer.parseInt(sc.nextLine());
            verifikasiPemilih(usia);
        } catch (NumberFormatException e) {
            System.out.println("Input harus berupa angka!");
        } catch (InvalidAgeException e) {
            // Menangkap custom exception kita sendiri
            System.out.println("GAGAL VERIFIKASI: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}