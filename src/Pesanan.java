import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Kelas Pesanan untuk mencatat pesanan pelanggan
 * Menangani koleksi item yang dipesan beserta perhitungan total
 */
public class Pesanan {
    private ArrayList<MenuItem> itemPesanan;
    private ArrayList<Integer> jumlahItem;
    private String namaPelanggan;
    private Date tanggalPesanan;
    private static final String FILE_STRUK = "data/struk";

    /**
     * Constructor untuk Pesanan
     * @param namaPelanggan Nama pelanggan yang memesan
     */
    public Pesanan(String namaPelanggan) {
        this.itemPesanan = new ArrayList<>();
        this.jumlahItem = new ArrayList<>();
        this.namaPelanggan = namaPelanggan;
        this.tanggalPesanan = new Date();
        buatDirektoriData();
    }

    /**
     * Membuat direktori data jika belum ada
     */
    private void buatDirektoriData() {
        File dir = new File("data");
        if (!dir.exists()) {
            dir.mkdir();
        }
    }

    /**
     * Menambahkan item ke pesanan
     * @param item Item yang akan ditambahkan
     * @param jumlah Jumlah item yang dipesan
     */
    public void tambahItem(MenuItem item, int jumlah) {
        if (item == null || jumlah <= 0) {
            throw new IllegalArgumentException("Item tidak boleh null dan jumlah harus positif!");
        }

        // Cek apakah item sudah ada dalam pesanan
        for (int i = 0; i < itemPesanan.size(); i++) {
            if (itemPesanan.get(i).getNama().equalsIgnoreCase(item.getNama())) {
                jumlahItem.set(i, jumlahItem.get(i) + jumlah);
                System.out.println("✓ Jumlah item diperbarui!");
                return;
            }
        }

        itemPesanan.add(item);
        jumlahItem.add(jumlah);
        System.out.println("✓ Item berhasil ditambahkan ke pesanan!");
    }

    /**
     * Menghapus item dari pesanan
     * @param nama Nama item yang akan dihapus
     */
    public void hapusItem(String nama) {
        for (int i = 0; i < itemPesanan.size(); i++) {
            if (itemPesanan.get(i).getNama().equalsIgnoreCase(nama)) {
                itemPesanan.remove(i);
                jumlahItem.remove(i);
                System.out.println("✓ Item berhasil dihapus dari pesanan!");
                return;
            }
        }
        throw new ItemNotFoundException("Item dengan nama '" + nama + "' tidak ada dalam pesanan!");
    }

    /**
     * Menghitung total harga pesanan tanpa diskon
     * @return Total harga pesanan
     */
    public double hitungTotal() {
        double total = 0;
        for (int i = 0; i < itemPesanan.size(); i++) {
            MenuItem item = itemPesanan.get(i);
            int jumlah = jumlahItem.get(i);
            total += item.getHarga() * jumlah;
        }
        return total;
    }

    /**
     * Menghitung diskon berdasarkan item diskon dalam pesanan
     * @return Nilai diskon total
     */
    public double hitungDiskonTotal() {
        double diskonTotal = 0;
        for (MenuItem item : itemPesanan) {
            if (item instanceof Diskon) {
                Diskon d = (Diskon) item;
                // Diskon diterapkan pada total (untuk demo, diterapkan pada harga base 100k)
                diskonTotal += d.hitungDiskon(100000);
            }
        }
        return diskonTotal;
    }

    /**
     * Menghitung total akhir setelah diskon
     * @return Total harga pesanan setelah diskon
     */
    public double hitungTotalAkhir() {
        return hitungTotal() - hitungDiskonTotal();
    }

    /**
     * Menampilkan pesanan saat ini
     */
    public void tampilkanPesanan() {
        if (itemPesanan.isEmpty()) {
            System.out.println("Pesanan masih kosong!");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║               PESANAN SAAT INI");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║ Pelanggan : " + namaPelanggan);
        System.out.println("╠════════════════════════════════════════════════════════╣");

        for (int i = 0; i < itemPesanan.size(); i++) {
            MenuItem item = itemPesanan.get(i);
            int jumlah = jumlahItem.get(i);
            double subtotal = item.getHarga() * jumlah;
            System.out.printf("║ %d. %s x%d = Rp %.2f\n", i + 1, item.getNama(), jumlah, subtotal);
        }

        System.out.println("╚════════════════════════════════════════════════════════╝\n");
    }

    /**
     * Menampilkan struk pesanan dengan format rapi
     */
    public void tampilkanStruk() {
        if (itemPesanan.isEmpty()) {
            System.out.println("Pesanan masih kosong!");
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        System.out.println("\n");
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║                     STRUK PESANAN");
        System.out.println("║                   RESTORAN KAMI");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║ Tanggal      : " + sdf.format(tanggalPesanan));
        System.out.println("║ Pelanggan    : " + namaPelanggan);
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║ Item                              Jumlah      Harga");
        System.out.println("╠════════════════════════════════════════════════════════╣");

        for (int i = 0; i < itemPesanan.size(); i++) {
            MenuItem item = itemPesanan.get(i);
            int jumlah = jumlahItem.get(i);
            double subtotal = item.getHarga() * jumlah;
            System.out.printf("║ %-32s %2d x %9.2f\n", item.getNama(), jumlah, item.getHarga());
            System.out.printf("║ %-45s Rp %.2f\n", "", subtotal);
        }

        double totalSebelumDiskon = hitungTotal();
        double totalDiskon = hitungDiskonTotal();
        double totalAkhir = hitungTotalAkhir();

        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.printf("║ Subtotal                              Rp %.2f\n", totalSebelumDiskon);
        if (totalDiskon > 0) {
            System.out.printf("║ Diskon                               Rp %.2f\n", totalDiskon);
        }
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.printf("║ TOTAL                                Rp %.2f\n", totalAkhir);
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    /**
     * Menyimpan struk ke file
     */
    public void simpanStrukKeFile() {
        if (itemPesanan.isEmpty()) {
            System.out.println("Pesanan masih kosong!");
            return;
        }

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyyHHmmss");
            String filename = FILE_STRUK + "_" + namaPelanggan + "_" + sdf.format(tanggalPesanan) + ".txt";

            try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
                writer.println("========================================");
                writer.println("           STRUK PESANAN");
                writer.println("         RESTORAN KAMI");
                writer.println("========================================");
                writer.println("Tanggal      : " + new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(tanggalPesanan));
                writer.println("Pelanggan    : " + namaPelanggan);
                writer.println("========================================");
                writer.println("Item                        Jumlah Harga");
                writer.println("========================================");

                for (int i = 0; i < itemPesanan.size(); i++) {
                    MenuItem item = itemPesanan.get(i);
                    int jumlah = jumlahItem.get(i);
                    double subtotal = item.getHarga() * jumlah;
                    writer.printf("%s x%d = Rp %.2f\n", item.getNama(), jumlah, subtotal);
                }

                double totalSebelumDiskon = hitungTotal();
                double totalDiskon = hitungDiskonTotal();
                double totalAkhir = hitungTotalAkhir();

                writer.println("========================================");
                writer.printf("Subtotal                    Rp %.2f\n", totalSebelumDiskon);
                if (totalDiskon > 0) {
                    writer.printf("Diskon                      Rp %.2f\n", totalDiskon);
                }
                writer.println("========================================");
                writer.printf("TOTAL                       Rp %.2f\n", totalAkhir);
                writer.println("========================================");
                writer.println("\nTerima kasih telah berbelanja!");
            }

            System.out.println("✓ Struk berhasil disimpan ke file: " + filename);
        } catch (IOException e) {
            System.err.println("✗ Error saat menyimpan struk: " + e.getMessage());
        }
    }

    // Getter methods
    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public int getJumlahItem() {
        return itemPesanan.size();
    }

    public ArrayList<MenuItem> getItemPesanan() {
        return new ArrayList<>(itemPesanan);
    }
}
