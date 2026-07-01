package kos;

/**
 * Subclass PenghuniBulanan.
 * Mendemonstrasikan: INHERITANCE (extends Penghuni) dan POLYMORPHISM
 * (override method hitungSewa() dengan rumus khusus penghuni bulanan).
 */
public class PenghuniBulanan extends Penghuni {

    // Atribut tambahan khusus untuk penghuni bulanan
    private int jumlahBulan;

    public PenghuniBulanan(String id, String nama, String noHp, String tanggalMasuk, int jumlahBulan) {
        super(id, nama, noHp, tanggalMasuk); // panggil constructor parent
        this.jumlahBulan = jumlahBulan;
    }

    public int getJumlahBulan() {
        return jumlahBulan;
    }

    public void setJumlahBulan(int jumlahBulan) {
        this.jumlahBulan = jumlahBulan;
    }

    /**
     * POLYMORPHISM: penghuni bulanan bayar penuh sesuai jumlah bulan,
     * tanpa diskon apapun.
     */
    @Override
    public double hitungSewa(double hargaDasar) {
        return hargaDasar * jumlahBulan;
    }

    @Override
    public String getTipePenghuni() {
        return "Bulanan";
    }
}
