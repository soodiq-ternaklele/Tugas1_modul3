#  Program Nota Pemesanan Roti Bakar

##  Deskripsi
Program ini merupakan aplikasi **Java sederhana** berbasis **console (CLI)** yang digunakan untuk membuat nota pemesanan *Roti Bakar*.  
Tersedia tiga varian rasa:
- Vanila
- Coklat
- Kacang

Pengguna memilih rasa dan jumlah pesanan, lalu sistem menampilkan total harga beserta nota transaksi.

---

##  Fitur Program
- Menampilkan menu tiga rasa Roti Bakar.
- Menerima input rasa dan jumlah pesanan dari pengguna.
- Menghitung total pembayaran secara otomatis.
- Menampilkan nota sederhana di terminal.

---

##  Konsep yang Digunakan
- **Input / Output dasar** menggunakan `Scanner`.
- **Percabangan** menggunakan `switch-case`.
- **Variabel dan operator aritmetika** untuk perhitungan harga.
- Struktur kode mudah dikembangkan menjadi sistem pemesanan yang lebih kompleks (misal: multiple item, diskon, struk ke file, dsb).

---

##  Cara Menjalankan
1. Pastikan sudah terpasang **Java JDK 17** atau versi lebih baru.
2. Simpan file dengan nama `RotiBakarApp.java`.
3. Buka terminal pada folder proyek, lalu jalankan perintah:
   ```bash
   javac RotiBakarApp.java
   java RotiBakarApp
