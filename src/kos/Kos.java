package kos;

import java.util.ArrayList;
import java.util.List;

/**
 * Class Kos.
 * Class "manager" yang menyimpan & mengelola seluruh data kamar dan penghuni.
 * Mendemonstrasikan: ARRAY (daftarKamar), PERULANGAN (for-each di semua method),
 * SELEKSI (if di dalam loop), dan ERROR HANDLING (throws KosException).
 */
public class Kos {

    // ARRAY murni (bukan ArrayList) -> jumlah kamar kos memang tetap/fix
    private Kamar[] daftarKamar;

    // ArrayList karena jumlah penghuni & riwayat bayar sifatnya dinamis
    private List<Penghuni> daftarPenghuni;
    private List<Pembayaran> riwayatPembayaran;

    public Kos(int jumlahKamar) {
        daftarKamar = new Kamar[jumlahKamar];
        daftarPenghuni = new ArrayList<>();
        riwayatPembayaran = new ArrayList<>();
    }

    public void tambahKamar(int index, Kamar kamar) throws KosException {
        if (index < 0 || index >= daftarKamar.length) {
            throw new KosException("Index kamar di luar batas array (0 - " + (daftarKamar.length - 1) + ")");
        }
        daftarKamar[index] = kamar;
    }

    public Kamar[] getDaftarKamar() {
        return daftarKamar;
    }

    public List<Penghuni> getDaftarPenghuni() {
        return daftarPenghuni;
    }

    public List<Pembayaran> getRiwayatPembayaran() {
        return riwayatPembayaran;
    }

    /**
     * PERULANGAN + SELEKSI: cari kamar kosong sesuai tipe yang diminta.
     */
    public Kamar cariKamarKosong(String tipe) {
        for (Kamar k : daftarKamar) {
            if (k != null && !k.isTerisi() && k.getTipe().equalsIgnoreCase(tipe)) {
                return k;
            }
        }
        return null;
    }

    /**
     * PERULANGAN + ERROR HANDLING: cari kamar berdasarkan nomor,
     * lempar exception kalau tidak ditemukan.
     */
    public Kamar cariKamarByNomor(String nomor) throws KosException {
        for (Kamar k : daftarKamar) {
            if (k != null && k.getNomorKamar().equalsIgnoreCase(nomor)) {
                return k;
            }
        }
        throw new KosException("Kamar dengan nomor '" + nomor + "' tidak ditemukan!");
    }

    public void daftarkanPenghuni(Penghuni penghuni, String nomorKamar) throws KosException {
        Kamar kamar = cariKamarByNomor(nomorKamar);
        if (kamar.isTerisi()) {
            throw new KosException("Kamar " + nomorKamar + " sudah terisi, tidak bisa didaftarkan lagi!");
        }
        kamar.tempatkanPenghuni(penghuni);
        daftarPenghuni.add(penghuni);
    }

    public void checkOutPenghuni(String idPenghuni) throws KosException {
        for (Kamar k : daftarKamar) {
            if (k != null && k.isTerisi() && k.getPenghuni().getId().equalsIgnoreCase(idPenghuni)) {
                k.kosongkan();
                daftarPenghuni.removeIf(p -> p.getId().equalsIgnoreCase(idPenghuni));
                return;
            }
        }
        throw new KosException("Penghuni dengan ID '" + idPenghuni + "' tidak ditemukan di kamar manapun!");
    }

    /**
     * Cari objek Kamar yang sedang dihuni oleh penghuni tertentu.
     */
    public Kamar cariKamarByIdPenghuni(String idPenghuni) throws KosException {
        for (Kamar k : daftarKamar) {
            if (k != null && k.isTerisi() && k.getPenghuni().getId().equalsIgnoreCase(idPenghuni)) {
                return k;
            }
        }
        throw new KosException("Penghuni dengan ID '" + idPenghuni + "' tidak menghuni kamar manapun!");
    }

    /**
     * POLYMORPHISM beraksi di sini: setiap Penghuni (entah Bulanan/Tahunan)
     * dipanggil method hitungSewa() yang SAMA, tapi hasilnya beda
     * tergantung objek aslinya.
     */
    public double totalPemasukanSewa() {
        double total = 0;
        for (Kamar k : daftarKamar) {
            if (k != null && k.isTerisi()) {
                total += k.getPenghuni().hitungSewa(k.getHargaDasar());
            }
        }
        return total;
    }

    public double totalDendaTerkumpul() {
        double total = 0;
        for (Pembayaran p : riwayatPembayaran) {
            total += p.getDenda();
        }
        return total;
    }
}
