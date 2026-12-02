public class RekeningTidakDitemukanException  extends Exception {
    public RekeningTidakDitemukanException(String nomorRekening) {
        super("Rekening tujuan '" + nomorRekening + "' tidak ditemukan.");
    }
}