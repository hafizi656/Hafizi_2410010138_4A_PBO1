package kos;

/**
 * Class abstract Penghuni.
 * Ini adalah PARENT CLASS untuk seluruh tipe penghuni kos.
 * Mendemonstrasikan: Class, Atribut, Constructor, Encapsulation, Accessor & Mutator.
 */
public abstract class Penghuni {

    // ===== ATRIBUT (private -> ENCAPSULATION) =====
    private String id;
    private String nama;
    private String noHp;
    private String tanggalMasuk; // format yyyy-mm-dd

    // ===== CONSTRUCTOR =====
    public Penghuni(String id, String nama, String noHp, String tanggalMasuk) {
        this.id = id;
        this.nama = nama;
        this.noHp = noHp;
        this.tanggalMasuk = tanggalMasuk;
    }

    // ===== ACCESSOR (getter) =====
    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getNoHp() {
        return noHp;
    }

    public String getTanggalMasuk() {
        return tanggalMasuk;
    }

    // ===== MUTATOR (setter) =====
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    /**
     * Method abstract: setiap subclass WAJIB punya cara hitung sewa sendiri.
     * Inilah dasar dari POLYMORPHISM nanti (dipanggil sama, hasil beda-beda
     * tergantung objek aslinya).
     */
    public abstract double hitungSewa(double hargaDasar);

    /**
     * Method abstract untuk menampilkan tipe penghuni (Bulanan/Tahunan).
     */
    public abstract String getTipePenghuni();

    @Override
    public String toString() {
        return String.format("%-6s %-15s %-15s %-12s %-10s",
                id, nama, noHp, tanggalMasuk, getTipePenghuni());
    }
}
