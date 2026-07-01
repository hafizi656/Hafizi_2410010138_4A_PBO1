package kos;

/**
 * Class Kamar.
 * Mendemonstrasikan: Class, Object, Atribut, Constructor, Encapsulation,
 * Accessor & Mutator.
 */
public class Kamar {

    // ===== ATRIBUT (private -> ENCAPSULATION) =====
    private String nomorKamar;
    private String tipe;       // "Standar" atau "VIP"
    private double hargaDasar;
    private boolean terisi;
    private Penghuni penghuni; // null jika kamar masih kosong

    // ===== CONSTRUCTOR =====
    public Kamar(String nomorKamar, String tipe, double hargaDasar) {
        this.nomorKamar = nomorKamar;
        this.tipe = tipe;
        this.hargaDasar = hargaDasar;
        this.terisi = false;
        this.penghuni = null;
    }

    // ===== ACCESSOR =====
    public String getNomorKamar() {
        return nomorKamar;
    }

    public String getTipe() {
        return tipe;
    }

    public double getHargaDasar() {
        return hargaDasar;
    }

    public boolean isTerisi() {
        return terisi;
    }

    public Penghuni getPenghuni() {
        return penghuni;
    }

    // ===== MUTATOR =====
    public void setHargaDasar(double hargaDasar) {
        this.hargaDasar = hargaDasar;
    }

    public void tempatkanPenghuni(Penghuni p) {
        this.penghuni = p;
        this.terisi = true;
    }

    public void kosongkan() {
        this.penghuni = null;
        this.terisi = false;
    }

    @Override
    public String toString() {
        String status = terisi ? "Tidak Tersedia (" + penghuni.getNama() + ")" : "Kosong";
        return String.format("%-6s %-10s Rp%-12.0f %s", nomorKamar, tipe, hargaDasar, status);
    }
}
