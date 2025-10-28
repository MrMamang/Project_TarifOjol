Program Penghitung Tarif Ojek Online

Ini adalah program konsol Java sederhana yang dibuat untuk memenuhi Tugas Modul 2 & 3 Mata Kuliah Pemrograman Lanjut.

Program ini berfungsi untuk menghitung total tarif perjalanan ojek online berdasarkan jarak tempuh dan estimasi waktu perjalanan.

1. Informasi Pembuat

Nama: Faris Ramadhan Riyanto

NIM: 202410370110402

2. Deskripsi Program

Program ini mensimulasikan perhitungan biaya dasar layanan ojek online. Program akan meminta pengguna untuk memasukkan dua data:

Total jarak perjalanan (dalam kilometer).

Estimasi waktu tempuh (dalam menit).

Berdasarkan input tersebut, program akan menghitung total tarif menggunakan formula yang telah ditentukan.

3. Logika Perhitungan

Total tarif dihitung menggunakan formula berikut:

Total Tarif = Tarif Awal + (Jarak × Tarif per KM) + (Waktu × Tarif per Menit)


Dengan rincian konstanta sebagai berikut:

Tarif Awal: Rp 5.000

Tarif per KM: Rp 2.000

Tarif per Menit: Rp 100

4. Cara Menjalankan Program

Program ini dapat dijalankan melalui IDE Java (seperti IntelliJ IDEA, Eclipse, dll.) atau melalui terminal.

Melalui IDE (Rekomendasi)

Buka proyek ini di IntelliJ IDEA (atau IDE lain).

Buka file OjekOnline.java.

Klik kanan di dalam file dan pilih "Run 'OjekOnline.main()'".

Melalui Terminal (Command Line)

Buka terminal atau Command Prompt.

Navigasi ke direktori (folder) tempat file OjekOnline.java disimpan.

Kompilasi (compile) file Java:

javac OjekOnline.java


Jalankan program:

java OjekOnline


Ikuti instruksi di layar untuk memasukkan jarak dan waktu.

5. Contoh Penggunaan (Output Program)

Saat program dijalankan, berikut adalah contoh interaksi yang akan muncul di konsol:

=== Program Penghitung Tarif Ojek Online ===
Masukkan jarak (km): 10.5
Masukkan waktu tempuh (menit): 20
Total tarif: Rp 28000.0


Rincian Perhitungan Contoh:

Tarif Awal: Rp 5.000

Tarif Jarak: 10.5 km * Rp 2.000 = Rp 21.000

Tarif Waktu: 20 menit * Rp 100 = Rp 2.000

Total: Rp 5.000 + Rp 21.000 + Rp 2.000 = Rp 28.000