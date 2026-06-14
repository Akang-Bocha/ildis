import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Kelas utama RestaurantManagement
 * Mengelola aplikasi manajemen restoran dengan menu interaktif
 * Mengimplementasikan semua konsep OOP: inheritance, encapsulation, polymorphism, abstraction
 */
public class RestaurantManagement {
    private Menu menu;
    private Scanner scanner;
    private boolean running;

    /**
     * Constructor untuk RestaurantManagement
     */
    public RestaurantManagement() {
        this.menu = new Menu();
        this.scanner = new Scanner(System.in);
        this.running = true;
        initializeMenuDefault();
    }

    /**
     * Menginisialisasi menu dengan beberapa item default
     */
    private void initializeMenuDefault() {
        // Jika menu kosong, tambahkan beberapa item default
        if (menu.getJumlahItem() == 0) {
            try {
                menu.tambahItem(new Makanan("Nasi Goreng", 35000, "Nasi", "Nasi"));
                menu.tambahItem(new Makanan("Mie Ayam", 25000, "Mie", "Mie"));
                menu.tambahItem(new Makanan("Ayam Bakar", 45000, "Daging", "Ayam"));
                menu.tambahItem(new Minuman("Kopi Hitam", 8000, "Kopi", "Kopi"));
                menu.tambahItem(new Minuman("Jus Jeruk", 12000, "Jus", "Jeruk"));
                menu.tambahItem(new Minuman("Es Teh Manis", 5000, "Teh", "Teh"));
                menu.tambahItem(new Diskon("Diskon 10%", 0, "Umum", 10));
                menu.tambahItem(new Diskon("Diskon 15%", 50000, "Pembelian Minimal", 15));
                menu.simpanKeFile();
            } catch (Exception e) {
                System.err.println("Error saat inisialisasi menu default: " + e.getMessage());
            }
        }
    }

    /**
     * Menampilkan menu utama aplikasi
     */
    public void tampilkanMenuUtama() {
        System.out.println("\n");
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║        SISTEM MANAJEMEN RESTORAN");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║ 1. Tambah Item Menu (Makanan/Minuman/Diskon)");
        System.out.println("║ 2. Hapus Item Menu");
        System.out.println("║ 3. Tampilkan Menu Restoran");
        System.out.println("║ 4. Lihat Detail Menu");
        System.out.println("║ 5. Buat Pesanan Baru");
        System.out.println("║ 6. Keluar");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.print("\nPilih menu (1-6): ");
    }

    /**
     * Method untuk menambah item menu
     */
    private void tambahItemMenu() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║             TAMBAH ITEM MENU");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║ 1. Tambah Makanan");
        System.out.println("║ 2. Tambah Minuman");
        System.out.println("║ 3. Tambah Diskon");
        System.out.println("║ 4. Kembali");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.print("Pilih (1-4): ");

        try {
            int pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    tambahMakanan();
                    break;
                case 2:
                    tambahMinuman();
                    break;
                case 3:
                    tambahDiskon();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } catch (InputMismatchException e) {
            System.out.println("✗ Input tidak valid! Silakan masukkan angka.");
            scanner.nextLine();
        }
    }

    /**
     * Menambah makanan ke menu
     */
    private void tambahMakanan() {
        System.out.println("\n--- Tambah Makanan ---");
        System.out.print("Nama Makanan: ");
        String nama = scanner.nextLine();

        System.out.print("Harga: Rp ");
        try {
            double harga = scanner.nextDouble();
            scanner.nextLine();

            if (harga < 0) {
                System.out.println("✗ Harga tidak boleh negatif!");
                return;
            }

            System.out.print("Kategori (Nasi/Mie/Daging/dll): ");
            String kategori = scanner.nextLine();

            System.out.print("Jenis Makanan: ");
            String jenis = scanner.nextLine();

            menu.tambahItem(new Makanan(nama, harga, kategori, jenis));
            menu.simpanKeFile();
        } catch (InputMismatchException e) {
            System.out.println("✗ Input tidak valid!");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

    /**
     * Menambah minuman ke menu
     */
    private void tambahMinuman() {
        System.out.println("\n--- Tambah Minuman ---");
        System.out.print("Nama Minuman: ");
        String nama = scanner.nextLine();

        System.out.print("Harga: Rp ");
        try {
            double harga = scanner.nextDouble();
            scanner.nextLine();

            if (harga < 0) {
                System.out.println("✗ Harga tidak boleh negatif!");
                return;
            }

            System.out.print("Kategori (Kopi/Teh/Jus/dll): ");
            String kategori = scanner.nextLine();

            System.out.print("Jenis Minuman: ");
            String jenis = scanner.nextLine();

            menu.tambahItem(new Minuman(nama, harga, kategori, jenis));
            menu.simpanKeFile();
        } catch (InputMismatchException e) {
            System.out.println("✗ Input tidak valid!");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

    /**
     * Menambah diskon ke menu
     */
    private void tambahDiskon() {
        System.out.println("\n--- Tambah Diskon ---");
        System.out.print("Nama Diskon/Promo: ");
        String nama = scanner.nextLine();

        System.out.print("Kategori: ");
        String kategori = scanner.nextLine();

        System.out.print("Persentase Diskon (0-100): ");
        try {
            double persentase = scanner.nextDouble();
            scanner.nextLine();

            if (persentase < 0 || persentase > 100) {
                System.out.println("✗ Persentase harus antara 0-100!");
                return;
            }

            System.out.print("Harga Minimal (0 jika tidak ada): Rp ");
            double hargaMinimal = scanner.nextDouble();
            scanner.nextLine();

            menu.tambahItem(new Diskon(nama, hargaMinimal, kategori, persentase));
            menu.simpanKeFile();
        } catch (InputMismatchException e) {
            System.out.println("✗ Input tidak valid!");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

    /**
     * Menghapus item dari menu
     */
    private void hapusItemMenu() {
        menu.tampilkanMenu();
        System.out.print("Masukkan nama item yang akan dihapus: ");
        String nama = scanner.nextLine();

        try {
            menu.hapusItem(nama);
            menu.simpanKeFile();
        } catch (ItemNotFoundException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

    /**
     * Menampilkan menu restoran
     */
    private void tampilkanMenuRestoran() {
        menu.tampilkanMenu();
    }

    /**
     * Menampilkan detail menu
     */
    private void lihatDetailMenu() {
        menu.tampilkanMenuDetail();
    }

    /**
     * Membuat pesanan baru
     */
    private void buatPesananBaru() {
        System.out.println("\n--- BUAT PESANAN BARU ---");
        System.out.print("Nama Pelanggan: ");
        String namaPelanggan = scanner.nextLine();

        Pesanan pesanan = new Pesanan(namaPelanggan);

        boolean selesai = false;
        while (!selesai) {
            System.out.println("\n╔════════════════════════════════════════════════════════╗");
            System.out.println("║             MENU PESANAN");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            System.out.println("║ 1. Tambah Item ke Pesanan");
            System.out.println("║ 2. Lihat Pesanan");
            System.out.println("║ 3. Hapus Item dari Pesanan");
            System.out.println("║ 4. Lihat Struk");
            System.out.println("║ 5. Simpan Struk ke File");
            System.out.println("║ 6. Selesai Memesan");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            System.out.print("Pilih (1-6): ");

            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine();

                switch (pilihan) {
                    case 1:
                        tambahItemKePesanan(pesanan);
                        break;
                    case 2:
                        pesanan.tampilkanPesanan();
                        break;
                    case 3:
                        hapusItemDariPesanan(pesanan);
                        break;
                    case 4:
                        pesanan.tampilkanStruk();
                        break;
                    case 5:
                        pesanan.simpanStrukKeFile();
                        break;
                    case 6:
                        selesai = true;
                        break;
                    default:
                        System.out.println("Pilihan tidak valid!");
                }
            } catch (InputMismatchException e) {
                System.out.println("✗ Input tidak valid! Silakan masukkan angka.");
                scanner.nextLine();
            }
        }
    }

    /**
     * Menambah item ke pesanan
     */
    private void tambahItemKePesanan(Pesanan pesanan) {
        menu.tampilkanMenu();
        System.out.print("Nama item yang dipesan: ");
        String nama = scanner.nextLine();

        System.out.print("Jumlah: ");
        try {
            int jumlah = scanner.nextInt();
            scanner.nextLine();

            if (jumlah <= 0) {
                System.out.println("✗ Jumlah harus positif!");
                return;
            }

            try {
                MenuItem item = menu.cariItem(nama);
                pesanan.tambahItem(item, jumlah);
            } catch (ItemNotFoundException e) {
                System.out.println("✗ " + e.getMessage());
            }
        } catch (InputMismatchException e) {
            System.out.println("✗ Input tidak valid!");
            scanner.nextLine();
        }
    }

    /**
     * Menghapus item dari pesanan
     */
    private void hapusItemDariPesanan(Pesanan pesanan) {
        pesanan.tampilkanPesanan();
        System.out.print("Nama item yang akan dihapus: ");
        String nama = scanner.nextLine();

        try {
            pesanan.hapusItem(nama);
        } catch (ItemNotFoundException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

    /**
     * Menjalankan aplikasi
     */
    public void run() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║    SELAMAT DATANG DI SISTEM MANAJEMEN RESTORAN");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        while (running) {
            tampilkanMenuUtama();
            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine();

                switch (pilihan) {
                    case 1:
                        tambahItemMenu();
                        break;
                    case 2:
                        hapusItemMenu();
                        break;
                    case 3:
                        tampilkanMenuRestoran();
                        break;
                    case 4:
                        lihatDetailMenu();
                        break;
                    case 5:
                        buatPesananBaru();
                        break;
                    case 6:
                        running = false;
                        System.out.println("\n✓ Terima kasih telah menggunakan Sistem Manajemen Restoran!");
                        System.out.println("Sampai jumpa lagi!\n");
                        break;
                    default:
                        System.out.println("✗ Pilihan tidak valid! Silakan pilih 1-6.");
                }
            } catch (InputMismatchException e) {
                System.out.println("✗ Input tidak valid! Silakan masukkan angka.");
                scanner.nextLine();
            }
        }
    }

    /**
     * Main method - Entry point aplikasi
     */
    public static void main(String[] args) {
        RestaurantManagement app = new RestaurantManagement();
        app.run();
    }
}
