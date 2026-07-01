package kos;

/**
 * Subclass PenghuniTahunan.
 * Mendemonstrasikan: INHERITANCE (extends Penghuni) dan POLYMORPHISM
 * (override method hitungSewa() dengan rumus berbeda: dapat diskon 10%
 * karena komitmen sewa setahun).
 */
public class PenghuniTahunan extends Penghuni {

    private static final double DISKON = 0.10; // diskon 10% untuk sewa tahunan
    private static final int BULAN_PER_TAHUN = 12;

    public PenghuniTahunan(String id, String nama, String noHp, String tanggalMasuk) {
        super(id, nama, noHp, tanggalMasuk);
    }

    /**
     * POLYMORPHISM: penghuni tahunan dapat diskon 10% dari total 12 bulan.
     * Method dengan nama & parameter SAMA seperti di PenghuniBulanan,
     * tapi hasil hitungannya beda -> inilah inti polymorphism.
     */
    @Override
    public double hitungSewa(double hargaDasar) {
        double totalNormal = hargaDasar * BULAN_PER_TAHUN;
        return totalNormal - (totalNormal * DISKON);
    }

    @Override
    public String getTipePenghuni() {
        return "Tahunan";
    }
}
