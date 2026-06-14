import java.io.*;
import java.util.*;

/**
 * Kelas Menu untuk mengelola semua item menu restoran
 * Mengimplementasikan operasi CRUD pada menu
 */
public class Menu {
    private ArrayList<MenuItem> itemMenu;
    private static final String FILE_MENU = "data/menu.txt";

    /**
     * Constructor untuk Menu
     * Menginisialisasi ArrayList dan memuat data dari file jika ada
     */
    public Menu() {
        this.itemMenu = new ArrayList<>();
        buatDirektoriData();
        muatDariFile();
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
     * Menambahkan item menu baru
     * @param item Item menu yang akan ditambahkan
     */
    public void tambahItem(MenuItem item) {
        if (item != null) {
            itemMenu.add(item);
            System.out.println("✓ Item berhasil ditambahkan!");
        } else {
            throw new IllegalArgumentException("Item tidak boleh null!");
        }
    }

    /**
     * Menghapus item menu berdasarkan nama
     * @param nama Nama item yang akan dihapus
     * @return true jika item ditemukan dan dihapus, false sebaliknya
     */
    public boolean hapusItem(String nama) {
        for (MenuItem item : itemMenu) {
            if (item.getNama().equalsIgnoreCase(nama)) {
                itemMenu.remove(item);
                System.out.println("✓ Item berhasil dihapus!");
                return true;
            }
        }
        throw new ItemNotFoundException("Item dengan nama '" + nama + "' tidak ditemukan!");
    }

    /**
     * Mencari item menu berdasarkan nama
     * @param nama Nama item yang dicari
     * @return MenuItem jika ditemukan
     */
    public MenuItem cariItem(String nama) {
        for (MenuItem item : itemMenu) {
            if (item.getNama().equalsIgnoreCase(nama)) {
                return item;
            }
        }
        throw new ItemNotFoundException("Item dengan nama '" + nama + "' tidak ditemukan!");
    }

    /**
     * Menampilkan semua item menu
     */
    public void tampilkanMenu() {
        if (itemMenu.isEmpty()) {
            System.out.println("Menu masih kosong!");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║               MENU RESTORAN");
        System.out.println("╠════════════════════════════════════════════════════════╣");

        int no = 1;
        for (MenuItem item : itemMenu) {
            System.out.println("║ " + no + ". " + item);
            no++;
        }
        System.out.println("╚════════════════════════════════════════════════════════╝\n");
    }

    /**
     * Menampilkan detail menu (untuk inspeksi detail)
     */
    public void tampilkanMenuDetail() {
        if (itemMenu.isEmpty()) {
            System.out.println("Menu masih kosong!");
            return;
        }

        for (MenuItem item : itemMenu) {
            item.tampilMenu();
        }
    }

    /**
     * Mendapatkan semua item menu
     * @return ArrayList berisi semua MenuItem
     */
    public ArrayList<MenuItem> getSemuaItem() {
        return new ArrayList<>(itemMenu);
    }

    /**
     * Mendapatkan jumlah item menu
     */
    public int getJumlahItem() {
        return itemMenu.size();
    }

    /**
     * Menyimpan menu ke file
     */
    public void simpanKeFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_MENU))) {
            for (MenuItem item : itemMenu) {
                if (item instanceof Makanan) {
                    Makanan m = (Makanan) item;
                    writer.println("MAKANAN|" + m.getNama() + "|" + m.getHarga() + "|" + m.getKategori() + "|" + m.getJenisMakanan());
                } else if (item instanceof Minuman) {
                    Minuman m = (Minuman) item;
                    writer.println("MINUMAN|" + m.getNama() + "|" + m.getHarga() + "|" + m.getKategori() + "|" + m.getJenisMinuman());
                } else if (item instanceof Diskon) {
                    Diskon d = (Diskon) item;
                    writer.println("DISKON|" + d.getNama() + "|" + d.getHarga() + "|" + d.getKategori() + "|" + d.getPersentaseDiskon());
                }
            }
            System.out.println("✓ Menu berhasil disimpan ke file!");
        } catch (IOException e) {
            System.err.println("✗ Error saat menyimpan menu: " + e.getMessage());
        }
    }

    /**
     * Memuat menu dari file
     */
    private void muatDariFile() {
        File file = new File(FILE_MENU);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_MENU))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length < 5) continue;

                String tipe = parts[0];
                String nama = parts[1];
                double harga = Double.parseDouble(parts[2]);
                String kategori = parts[3];

                if (tipe.equals("MAKANAN")) {
                    itemMenu.add(new Makanan(nama, harga, kategori, parts[4]));
                } else if (tipe.equals("MINUMAN")) {
                    itemMenu.add(new Minuman(nama, harga, kategori, parts[4]));
                } else if (tipe.equals("DISKON")) {
                    double diskon = Double.parseDouble(parts[4]);
                    itemMenu.add(new Diskon(nama, harga, kategori, diskon));
                }
            }
        } catch (IOException e) {
            System.err.println("✗ Error saat memuat menu: " + e.getMessage());
        }
    }
}
