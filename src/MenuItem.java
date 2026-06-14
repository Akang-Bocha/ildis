/**
 * Kelas abstrak MenuItem yang menjadi dasar untuk semua item menu restoran
 * Mengimplementasikan konsep abstraksi dan inheritance dalam OOP
 */
public abstract class MenuItem {
    protected String nama;
    protected double harga;
    protected String kategori;

    /**
     * Constructor untuk MenuItem
     * @param nama Nama item menu
     * @param harga Harga item menu
     * @param kategori Kategori item menu
     */
    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    /**
     * Metode abstrak yang harus diimplementasikan oleh subclass
     * untuk menampilkan informasi menu
     */
    public abstract void tampilMenu();

    // Getter methods untuk encapsulation
    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public String getKategori() {
        return kategori;
    }

    // Setter methods untuk encapsulation
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setHarga(double harga) {
        if (harga >= 0) {
            this.harga = harga;
        } else {
            throw new IllegalArgumentException("Harga tidak boleh negatif!");
        }
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    @Override
    public String toString() {
        return String.format("%s - Rp %.2f (%s)", nama, harga, kategori);
    }
}
