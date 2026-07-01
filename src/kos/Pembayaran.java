package kos;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Class Pembayaran.
 * Mendemonstrasikan: Class, Atribut, Constructor, Encapsulation, Accessor,
 * dan SELEKSI (if-else berjenjang) untuk menghitung denda keterlambatan.
 */
public class Pembayaran {

    private String idPenghuni;
    private double jumlahBayar;
    private LocalDate tanggalBayar;
    private LocalDate jatuhTempo;
    private double denda;

    public Pembayaran(String idPenghuni, double jumlahBayar, LocalDate tanggalBayar, LocalDate jatuhTempo) {
        this.idPenghuni = idPenghuni;
        this.jumlahBayar = jumlahBayar;
        this.tanggalBayar = tanggalBayar;
        this.jatuhTempo = jatuhTempo;
        this.denda = hitungDenda();
    }

    /**
     * SELEKSI: aturan denda bertingkat berdasarkan berapa hari keterlambatan.
     * - Tidak telat / bayar lebih awal -> denda 0
     * - Telat 1-7 hari -> denda Rp20.000 per hari telat
     * - Telat lebih dari 7 hari -> denda Rp50.000 per hari telat (lebih berat)
     */
    private double hitungDenda() {
        long telat = ChronoUnit.DAYS.between(jatuhTempo, tanggalBayar);

        if (telat <= 0) {
            return 0;
        } else if (telat <= 7) {
            return 20000 * telat;
        } else {
            return 50000 * telat;
        }
    }

    public double getTotalBayar() {
        return jumlahBayar + denda;
    }

    public double getDenda() {
        return denda;
    }

    public String getIdPenghuni() {
        return idPenghuni;
    }

    public LocalDate getTanggalBayar() {
        return tanggalBayar;
    }

    @Override
    public String toString() {
        return String.format("Penghuni: %-10s | Sewa: Rp%-10.0f | Denda: Rp%-10.0f | Total: Rp%.0f",
                idPenghuni, jumlahBayar, denda, getTotalBayar());
    }
}
