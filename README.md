# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah aplikasi sederhana **Sistem Manajemen Kos/Kontrakan** menggunakan Java sebagai tugas akhir dari mata kuliah Pemrograman Berbasis Objek 1.

## Deskripsi

Aplikasi ini mengelola data kamar kos dan penghuninya. User dapat melihat daftar kamar, mendaftarkan penghuni baru dengan tipe Bulanan atau Tahunan, melakukan check-out penghuni, memproses pembayaran sewa termasuk perhitungan denda keterlambatan, serta melihat laporan total pemasukan.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Overriding, Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Cara Menjalankan

```bash
cd src
javac kos/*.java
java kos.Main
```

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `Penghuni`, `PenghuniBulanan`, `PenghuniTahunan`, `Kamar`, `Pembayaran`, `KosException`, `Kos`, dan `Main` adalah contoh dari class.

```java
public abstract class Penghuni {
    ...
}

public class PenghuniBulanan extends Penghuni {
    ...
}

public class Kamar {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, `new Kamar("K01", "Standar", 500000)` dan `new PenghuniBulanan(id, nama, noHp, tanggalMasuk, jumlahBulan)` adalah contoh pembuatan object.

```java
kos.tambahKamar(0, new Kamar("K01", "Standar", 500000));
penghuni = new PenghuniBulanan(id, nama, noHp, tanggalMasuk, jumlahBulan);
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, `id`, `nama`, `noHp`, dan `tanggalMasuk` adalah contoh atribut.

```java
private String id;
private String nama;
private String noHp;
private String tanggalMasuk;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam class `Penghuni` dan `PenghuniBulanan`.

```java
public Penghuni(String id, String nama, String noHp, String tanggalMasuk) {
    this.id = id;
    this.nama = nama;
    this.noHp = noHp;
    this.tanggalMasuk = tanggalMasuk;
}

public PenghuniBulanan(String id, String nama, String noHp, String tanggalMasuk, int jumlahBulan) {
    super(id, nama, noHp, tanggalMasuk);
    this.jumlahBulan = jumlahBulan;
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setNama` dan `setNoHp` adalah contoh method mutator.

```java
public void setNama(String nama) {
    this.nama = nama;
}

public void setNoHp(String noHp) {
    this.noHp = noHp;
}
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getId`, `getNama`, `getNoHp`, `getTanggalMasuk`, `getNomorKamar`, dan `getHargaDasar` adalah contoh method accessor.

```java
public String getNama() {
    return nama;
}

public double getHargaDasar() {
    return hargaDasar;
}
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. Pada kode ini, atribut `nomorKamar`, `hargaDasar`, dan `terisi` dienkapsulasi dan hanya bisa diakses melalui method getter dan setter.

```java
private String nomorKamar;
private double hargaDasar;
private boolean terisi;
```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `PenghuniBulanan` dan `PenghuniTahunan` mewarisi `Penghuni` dengan sintaks `extends`.

```java
public class PenghuniBulanan extends Penghuni {
    ...
}

public class PenghuniTahunan extends Penghuni {
    ...
}
```

9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda. Ini memungkinkan method-method dengan nama yang sama untuk berperilaku berbeda tergantung pada tipe objek yang mereka manipulasi. Pada kode ini, method `hitungSewa` di `Penghuni` bersifat abstract, kemudian di-override di `PenghuniBulanan` dengan rumus harga dikali jumlah bulan tanpa diskon, dan di-override lagi di `PenghuniTahunan` dengan rumus harga dikali 12 bulan dikurangi diskon 10 persen.

```java
// di Penghuni (abstract)
public abstract double hitungSewa(double hargaDasar);

// di PenghuniBulanan (overriding)
@Override
public double hitungSewa(double hargaDasar) {
    return hargaDasar * jumlahBulan;
}

// di PenghuniTahunan (overriding, rumus berbeda)
@Override
public double hitungSewa(double hargaDasar) {
    double totalNormal = hargaDasar * BULAN_PER_TAHUN;
    return totalNormal - (totalNormal * DISKON);
}
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `if else` dalam method `hitungDenda` di class `Pembayaran` dan seleksi `switch` dalam method `main` di class `Main`.

```java
private double hitungDenda() {
    if (telat <= 0) {
        return 0;
    } else if (telat <= 7) {
        return 20000 * telat;
    } else {
        return 50000 * telat;
    }
}

switch (pilihan) {
    case 1 -> tampilkanDaftarKamar();
    case 2 -> tambahPenghuni();
    ...
}
```

11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan loop `for` untuk mencari data kamar di `Kos` dan loop `do-while` untuk menampilkan menu utama di `Main`.

```java
for (Kamar k : daftarKamar) {
    if (k != null && k.getNomorKamar().equalsIgnoreCase(nomor)) {
        return k;
    }
}

do {
    tampilkanMenu();
    pilihan = bacaInt("Pilih menu: ");
    ...
} while (pilihan != 0);
```

12. **Input Output Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input dan method `System.out.print` serta `System.out.println` untuk menampilkan output.

```java
Scanner sc = new Scanner(System.in);
System.out.print("Nomor Kamar yang dipilih: ");
String nomorKamar = sc.nextLine().trim();

System.out.println("\n-- Daftar Kamar --");
```

13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, `Kamar[] daftarKamar = new Kamar[jumlahKamar]` adalah contoh penggunaan array.

```java
private Kamar[] daftarKamar;

public Kos(int jumlahKamar) {
    daftarKamar = new Kamar[jumlahKamar];
}
```

14. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, dibuat custom exception `KosException` dan digunakan `try catch` untuk menangani error seperti kamar tidak ditemukan, kamar sudah terisi, atau input yang tidak valid.

```java
public class KosException extends Exception {
    public KosException(String message) {
        super(message);
    }
}

try {
    switch (pilihan) {
        ...
    }
} catch (KosException e) {
    System.out.println("Terjadi kesalahan: " + e.getMessage());
} catch (Exception e) {
    System.out.println("Terjadi kesalahan tak terduga: " + e.getMessage());
}
```

## Usulan Nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: Hafizi
NPM: 2410010138
Kelas: 4A
