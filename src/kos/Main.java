package kos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Class Main - titik masuk program (entry point).
 * Mendemonstrasikan: IO SEDERHANA (Scanner & System.out), SELEKSI (switch-case),
 * PERULANGAN (do-while menu), dan ERROR HANDLING (try-catch berlapis).
 */
public class Main {

    static Scanner sc = new Scanner(System.in);
    static Kos kos = new Kos(5); // kos dengan 5 kamar

    public static void main(String[] args) {
        inisialisasiKamar();

        int pilihan;
        do {
            tampilkanMenu();
            pilihan = bacaInt("Pilih menu: ");

            try {
                switch (pilihan) {
                    case 1 -> tampilkanDaftarKamar();
                    case 2 -> tambahPenghuni();
                    case 3 -> checkOutPenghuni();
                    case 4 -> prosesPembayaran();
                    case 5 -> tampilkanDaftarPenghuni();
                    case 6 -> tampilkanLaporan();
                    case 0 -> System.out.println("Terima kasih, sampai jumpa!");
                    default -> System.out.println("Pilihan tidak valid, coba lagi.");
                }
            } catch (KosException e) {
                // ERROR HANDLING: exception khusus dari logika bisnis Kos
                System.out.println("Terjadi kesalahan: " + e.getMessage());
            } catch (Exception e) {
                // ERROR HANDLING: penjaga terakhir untuk error tak terduga
                System.out.println("Terjadi kesalahan tak terduga: " + e.getMessage());
            }

            System.out.println();
        } while (pilihan != 0);

        sc.close();
    }

    static void inisialisasiKamar() {
        try {
            kos.tambahKamar(0, new Kamar("K01", "Standar", 500000));
            kos.tambahKamar(1, new Kamar("K02", "Standar", 500000));
            kos.tambahKamar(2, new Kamar("K03", "VIP", 800000));
            kos.tambahKamar(3, new Kamar("K04", "VIP", 800000));
            kos.tambahKamar(4, new Kamar("K05", "Standar", 500000));
        } catch (KosException e) {
            System.out.println(e.getMessage());
        }
    }

    static void tampilkanMenu() {
        System.out.println("========================================");
        System.out.println("        MANAJEMEN KOS/KONTRAKAN        ");
        System.out.println("========================================");
        System.out.println("1. Lihat Daftar Kamar");
        System.out.println("2. Tambah Penghuni Baru");
        System.out.println("3. Check-out Penghuni");
        System.out.println("4. Proses Pembayaran Sewa");
        System.out.println("5. Lihat Daftar Penghuni");
        System.out.println("6. Lihat Laporan Pemasukan");
        System.out.println("0. Keluar");
    }

    /**
     * IO SEDERHANA + ERROR HANDLING: baca input angka, validasi kalau
     * yang diketik bukan angka (mencegah program crash).
     */
    static int bacaInt(String label) {
        while (true) {
            try {
                System.out.print(label);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka. Coba lagi.");
            }
        }
    }

    static void tampilkanDaftarKamar() {
        System.out.println("\n-- Daftar Kamar --");
        for (Kamar k : kos.getDaftarKamar()) {
            if (k != null) {
                System.out.println(k);
            }
        }
    }

    static void tambahPenghuni() throws KosException {
        System.out.print("Nomor Kamar yang dipilih: ");
        String nomorKamar = sc.nextLine().trim();

        // Validasi kamar dicek DULU di awal, sebelum minta data lainnya.
        // Kalau kamar tidak ada atau sudah terisi, proses langsung dihentikan
        // di sini, tidak perlu lanjut isi ID, nama, dll.
        Kamar kamarDipilih = kos.cariKamarByNomor(nomorKamar);
        if (kamarDipilih.isTerisi()) {
            throw new KosException("Kamar " + nomorKamar + " sudah terisi, tidak bisa didaftarkan lagi!");
        }

        System.out.print("ID Penghuni: ");
        String id = sc.nextLine().trim();

        System.out.print("Nama: ");
        String nama = sc.nextLine().trim();

        System.out.print("No HP: ");
        String noHp = sc.nextLine().trim();

        System.out.print("Tanggal Masuk (yyyy-mm-dd): ");
        String tanggalMasuk = sc.nextLine().trim();

        System.out.println("Tipe sewa: 1) Bulanan   2) Tahunan");
        int tipe = bacaInt("Pilih tipe: ");

        Penghuni penghuni;
        if (tipe == 1) {
            int jumlahBulan = bacaInt("Berapa bulan sewa: ");
            penghuni = new PenghuniBulanan(id, nama, noHp, tanggalMasuk, jumlahBulan);
        } else if (tipe == 2) {
            penghuni = new PenghuniTahunan(id, nama, noHp, tanggalMasuk);
        } else {
            System.out.println("Tipe tidak valid, proses dibatalkan.");
            return;
        }

        kos.daftarkanPenghuni(penghuni, nomorKamar);
        System.out.println("Penghuni berhasil didaftarkan ke kamar " + nomorKamar);
    }

    static void checkOutPenghuni() throws KosException {
        System.out.print("ID Penghuni yang check-out: ");
        String id = sc.nextLine().trim();
        kos.checkOutPenghuni(id);
        System.out.println("Penghuni berhasil check-out, kamar sekarang kosong.");
    }

    static void prosesPembayaran() throws KosException {
        System.out.print("ID Penghuni: ");
        String id = sc.nextLine().trim();

        Penghuni target = null;
        for (Penghuni p : kos.getDaftarPenghuni()) {
            if (p.getId().equalsIgnoreCase(id)) {
                target = p;
                break;
            }
        }
        if (target == null) {
            throw new KosException("Penghuni dengan ID '" + id + "' tidak ditemukan.");
        }

        Kamar kamarPenghuni = kos.cariKamarByIdPenghuni(id);
        double jumlahBayar = target.hitungSewa(kamarPenghuni.getHargaDasar());

        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;
        LocalDate jatuhTempo;
        LocalDate tanggalBayar;
        try {
            System.out.print("Tanggal jatuh tempo (yyyy-mm-dd): ");
            jatuhTempo = LocalDate.parse(sc.nextLine().trim(), formatter);

            System.out.print("Tanggal bayar (yyyy-mm-dd): ");
            tanggalBayar = LocalDate.parse(sc.nextLine().trim(), formatter);
        } catch (DateTimeParseException e) {
            // ERROR HANDLING: format tanggal salah ditangkap di sini
            throw new KosException("Format tanggal salah, gunakan format yyyy-mm-dd.");
        }

        Pembayaran pembayaran = new Pembayaran(id, jumlahBayar, tanggalBayar, jatuhTempo);
        kos.getRiwayatPembayaran().add(pembayaran);

        System.out.println("\nRincian pembayaran:");
        System.out.println(pembayaran);
    }

    static void tampilkanDaftarPenghuni() {
        System.out.println("\n-- Daftar Penghuni --");
        if (kos.getDaftarPenghuni().isEmpty()) {
            System.out.println("Belum ada penghuni.");
            return;
        }
        for (Penghuni p : kos.getDaftarPenghuni()) {
            System.out.println(p);
        }
    }

    static void tampilkanLaporan() {
        System.out.println("\n-- Laporan Pemasukan --");
        System.out.printf("Total pemasukan sewa     : Rp%.0f%n", kos.totalPemasukanSewa());
        System.out.printf("Total denda terkumpul    : Rp%.0f%n", kos.totalDendaTerkumpul());
    }
}
