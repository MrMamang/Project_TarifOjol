import java.util.Scanner;

/**
 * Merepresentasikan aplikasi sederhana untuk menghitung tarif Ojek Online.
 * Aplikasi ini adalah program konsol yang menghitung total tarif
 * berdasarkan tarif awal, tarif per kilometer, dan tarif per menit.
 *
 * @author Faris Ramdhan Riyanto
 * @version 1.0
 */
public class OjekOnline {

    /** Tarif dasar awal untuk setiap perjalanan. */
    public static final int TARIF_AWAL = 5000;
    /** Tarif yang dikenakan per kilometer perjalanan. */
    public static final int TARIF_PER_KM = 2000;
    /** Tarif yang dikenakan per menit perjalanan. */
    public static final int TARIF_PER_MENIT = 100;

    /** Menyimpan jarak perjalanan dalam kilometer (km). */
    private double jarak;
    /** Menyimpan estimasi waktu tempuh dalam menit. */
    private int waktu;

    /**
     * Metode utama (main) yang menjalankan aplikasi.
     * Metode ini menginisiasi aplikasi, mengambil input, menghitung tarif,
     * dan menampilkan hasilnya.
     *
     * @param args Argumen baris perintah (command line) - tidak digunakan dalam aplikasi ini.
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        OjekOnline app = new OjekOnline();

        // Menampilkan judul program
        Tampilkan_Judul();
        // Mengambil input dari pengguna
        Input_Data(app, input);

        // Melakukan perhitungan total tarif
        double Total_Tarif = TARIF_AWAL + (app.getJarak() * TARIF_PER_KM) + (app.getWaktu() * TARIF_PER_MENIT);

        // Menampilkan hasil akhir
        Tampilkan_Hasil(Total_Tarif);
    }

    /**
     * Menampilkan total tarif akhir ke konsol.
     *
     * @param tarif Total tarif yang telah dihitung.
     */
    private static void Tampilkan_Hasil(double tarif) {
        System.out.println("Total tarif: Rp " + tarif);
    }

    /**
     * Mengambil input jarak dan waktu dari pengguna melalui konsol.
     * Data yang diinput akan disimpan ke dalam objek OjekOnline.
     *
     * @param app   Objek OjekOnline untuk menyimpan data jarak dan waktu.
     * @param input Objek Scanner untuk membaca input pengguna.
     */
    private static void Input_Data(OjekOnline app, Scanner input) {
        System.out.print("Masukkan jarak (km): ");
        app.setJarak(input.nextDouble());

        System.out.print("Masukkan waktu tempuh (menit): ");
        app.setWaktu(input.nextInt());
    }

    /**
     * Menampilkan judul atau header aplikasi ke konsol.
     */
    private static void Tampilkan_Judul() {
        System.out.println("=== Program Penghitung Tarif Ojek Online ===");
        System.out.println("hai");
    }

    /**
     * Mendapatkan nilai jarak perjalanan.
     *
     * @return Jarak perjalanan dalam kilometer (km).
     */
    public double getJarak() {
        return jarak;
    }

    /**
     * Mengatur atau mengubah nilai jarak perjalanan.
     *
     * @param jarak Jarak baru yang akan diatur (dalam km).
     */
    public void setJarak(double jarak) {
        this.jarak = jarak;
    }

    /**
     * Mendapatkan nilai waktu tempuh.
     *
     * @return Waktu tempuh dalam menit.
     */
    public int getWaktu() {
        return waktu;
    }

    /**
     * Mengatur atau mengubah nilai waktu tempuh.
     *
     * @param waktu Waktu tempuh baru yang akan diatur (dalam menit).
     */
    public void setWaktu(int waktu) {
        this.waktu = waktu;
    }
}
