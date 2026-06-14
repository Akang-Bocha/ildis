/**
 * Kelas Makanan yang merupakan subclass dari MenuItem
 * Menambahkan atribut spesifik untuk makanan
 */
public class Makanan extends MenuItem {
    private String jenisMakanan;

    /**
     * Constructor untuk Makanan
     * @param nama Nama makanan
     * @param harga Harga makanan
     * @param kategori Kategori makanan
     * @param jenisMakanan Jenis makanan (misalnya: Nasi, Mie, Daging, dll)
     */
    public Makanan(String nama, double harga, String kategori, String jenisMakanan) {
        super(nama, harga, kategori);
        this.jenisMakanan = jenisMakanan;
    }

    /**
     * Getter untuk jenis makanan
     */
    public String getJenisMakanan() {
        return jenisMakanan;
    }

    /**
     * Setter untuk jenis makanan
     */
    public void setJenisMakanan(String jenisMakanan) {
        this.jenisMakanan = jenisMakanan;
    }

    /**
     * Implementasi metode abstrak tampilMenu()
     * Menampilkan informasi khusus tentang makanan
     */
    @Override
    public void tampilMenu() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║ MAKANAN");
        System.out.println("╠════════════════════════════════════╣");
        System.out.println("║ Nama          : " + nama);
        System.out.println("║ Jenis         : " + jenisMakanan);
        System.out.println("║ Kategori      : " + kategori);
        System.out.println("║ Harga         : Rp " + String.format("%.2f", harga));
        System.out.println("╚════════════════════════════════════╝");
    }

    @Override
    public String toString() {
        return String.format("[MAKANAN] %s (%s) - Rp %.2f", nama, jenisMakanan, harga);
    }
}
