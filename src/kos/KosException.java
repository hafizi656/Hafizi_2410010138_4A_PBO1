package kos;

/**
 * Custom Exception untuk seluruh kesalahan logika di sistem Kos.
 * Contoh: kamar tidak ditemukan, kamar sudah terisi, index di luar batas array, dsb.
 * Mendemonstrasikan: ERROR HANDLING (custom exception).
 */
public class KosException extends Exception {
    public KosException(String message) {
        super(message);
    }
}
