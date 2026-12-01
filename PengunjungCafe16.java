public class PengunjungCafe16{
public static void daftarPengunjung(String... namaPengunjung, int... nomorMeja) {
    System.out.println("Meja nomor " + nomorMeja);
    System.out.println("Daftar Nama Pengunjung:");
    for (String nama : namaPengunjung) {
        System.out.println("- " + nama);
    }
}

public static void main(String[] args) {
// pemanggilan
daftarPengunjung(5, "Ali", "Budi", "Citra");
daftarPengunjung(2);
}
}