import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LatihanTryWithResources {
    public static void main(String[] args) {
        String namaFile = "data.txt";

        // BufferedReader dideklarasikan di dalam tanda kurung try
        // -> otomatis ditutup di akhir blok (implements AutoCloseable)
        try (BufferedReader br = new BufferedReader(new FileReader(namaFile))) {
            String baris;
            int nomor = 1;
            System.out.println("=== Isi " + namaFile + " ===");
            while ((baris = br.readLine()) != null) {
                System.out.println(nomor + ". " + baris);
                nomor++;
            }
        } catch (IOException e) {
            // FileNotFoundException adalah turunan IOException
            System.out.println("Gagal membaca file '" + namaFile + "': " + e.getMessage());
        }
        // br.close() TIDAK perlu ditulis - sudah otomatis
        System.out.println("Program selesai.");
    }
}