public class LatihanMultiCatch {
    public static void main(String[] args) {
        String[] data = {"10", null, "abc", "20"};

        for (String s : data) {
            try {
                // Bisa melempar NullPointerException (jika s null)
                // atau NumberFormatException (jika s bukan angka)
                int nilai = Integer.parseInt(s);
                System.out.println("Parsed: " + nilai);
            } catch (NullPointerException | NumberFormatException e) {
                // Satu blok catch menangani dua tipe exception
                System.out.println("Input tidak valid [" + s + "]: " + e.getClass().getSimpleName());
            }
        }
    }
}

















