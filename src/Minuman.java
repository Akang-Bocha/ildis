/**
 * Kelas Minuman yang merupakan subclass dari MenuItem
 * Menambahkan atribut spesifik untuk minuman
 */
public class Minuman extends MenuItem {
    private String jenisMinuman;

    /**
     * Constructor untuk Minuman
     * @param nama Nama minuman
     * @param harga Harga minuman
     * @param kategori Kategori minuman
     * @param jenisMinuman Jenis minuman (misalnya: Kopi, Teh, Jus, Smoothie, dll)
     */
    public Minuman(String nama, double harga, String kategori, String jenisMinuman) {
        super(nama, harga, kategori);
        this.jenisMinuman = jenisMinuman;
    }

    /**
     * Getter untuk jenis minuman
     */
    public String getJenisMinuman() {
        return jenisMinuman;
    }

    /**
     * Setter untuk jenis minuman
     */
    public void setJenisMinuman(String jenisMinuman) {
        this.jenisMinuman = jenisMinuman;
    }

    /**
     * Implementasi metode abstrak tampilMenu()
     * Menampilkan informasi khusus tentang minuman
     */
    @Override
    public void tampilMenu() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║ MINUMAN");
        System.out.println("╠════════════════════════════════════╣");
        System.out.println("║ Nama          : " + nama);
        System.out.println("║ Jenis         : " + jenisMinuman);
        System.out.println("║ Kategori      : " + kategori);
        System.out.println("║ Harga         : Rp " + String.format("%.2f", harga));
        System.out.println("╚════════════════════════════════════╝");
    }

    @Override
    public String toString() {
        return String.format("[MINUMAN] %s (%s) - Rp %.2f", nama, jenisMinuman, harga);
    }
}
