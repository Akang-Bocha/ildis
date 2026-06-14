/**
 * Kelas Diskon yang merupakan subclass dari MenuItem
 * Digunakan untuk menerapkan diskon khusus pada menu
 */
public class Diskon extends MenuItem {
    private double persentaseDiskon;

    /**
     * Constructor untuk Diskon
     * @param nama Nama diskon/promo
     * @param harga Harga item yang didiskon (0 untuk diskon umum)
     * @param kategori Kategori diskon
     * @param persentaseDiskon Persentase diskon (0-100)
     */
    public Diskon(String nama, double harga, String kategori, double persentaseDiskon) {
        super(nama, harga, kategori);
        if (persentaseDiskon >= 0 && persentaseDiskon <= 100) {
            this.persentaseDiskon = persentaseDiskon;
        } else {
            throw new IllegalArgumentException("Persentase diskon harus antara 0-100!");
        }
    }

    /**
     * Getter untuk persentase diskon
     */
    public double getPersentaseDiskon() {
        return persentaseDiskon;
    }

    /**
     * Setter untuk persentase diskon
     */
    public void setPersentaseDiskon(double persentaseDiskon) {
        if (persentaseDiskon >= 0 && persentaseDiskon <= 100) {
            this.persentaseDiskon = persentaseDiskon;
        } else {
            throw new IllegalArgumentException("Persentase diskon harus antara 0-100!");
        }
    }

    /**
     * Metode untuk menghitung nilai diskon dari harga tertentu
     * @param hargaAsli Harga asli sebelum diskon
     * @return Nilai diskon dalam rupiah
     */
    public double hitungDiskon(double hargaAsli) {
        return hargaAsli * (persentaseDiskon / 100);
    }

    /**
     * Implementasi metode abstrak tampilMenu()
     * Menampilkan informasi tentang diskon yang ditawarkan
     */
    @Override
    public void tampilMenu() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║ DISKON/PROMO");
        System.out.println("╠════════════════════════════════════╣");
        System.out.println("║ Nama          : " + nama);
        System.out.println("║ Kategori      : " + kategori);
        System.out.println("║ Diskon        : " + String.format("%.2f%%", persentaseDiskon));
        if (harga > 0) {
            System.out.println("║ Harga Min     : Rp " + String.format("%.2f", harga));
        }
        System.out.println("╚════════════════════════════════════╝");
    }

    @Override
    public String toString() {
        return String.format("[DISKON] %s - %.2f%% diskon", nama, persentaseDiskon);
    }
}
