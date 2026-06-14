/**
 * Custom Exception untuk menangani kasus ketika item tidak ditemukan
 * dalam menu atau pesanan
 */
public class ItemNotFoundException extends RuntimeException {
    /**
     * Constructor dengan pesan error
     * @param message Pesan error yang akan ditampilkan
     */
    public ItemNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructor dengan pesan error dan cause
     * @param message Pesan error
     * @param cause Penyebab exception
     */
    public ItemNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
