import java.util.Scanner;

//1. Menampilkan sapaan dan daftar menu
public class Kafe16 {
  public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
     System.out.println("Selamat datang, " + namaPelanggan + "!");

     if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }  

    //2. Menghitung total harga satu jenis menu
     public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    // 3. Menghitung nominal diskon
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskon = 0;

        if (kodePromo.equals("DISKON50")) {
            diskon = total * 50 / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskon = total * 30 / 100;
        } else if (!kodePromo.equals("-")) {      // "-" = tidak memakai kode promo
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            diskon += total * 10 / 100;           // tambahan diskon member 10%
        }
        return diskon;
    }

    // 4. Program utama
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama pelanggan : ");
        String nama = sc.nextLine();
        System.out.print("Member (y/n)   : ");
        boolean isMember = sc.next().equalsIgnoreCase("y");
        System.out.print("Jam kunjung    : ");
        int jam = sc.nextInt();

        Menu(nama, isMember, jam);

        int totalHarga = 0;
        while (true) {
            System.out.print("Masukkan nomor menu (0 = selesai): ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu == 0) {
                break;
            }
            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan jumlah item: ");
            int banyakItem = sc.nextInt();
            totalHarga += hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);
        }

        System.out.print("Kode promo (ketik - jika tidak ada): ");
        String kodePromo = sc.next();

        int diskon = hitungDiskon(totalHarga, kodePromo, isMember);
        int totalBayar = totalHarga - diskon;

        System.out.println("Total harga   : Rp" + totalHarga);
        System.out.println("Diskon        : Rp" + diskon);
        System.out.println("Total dibayar : Rp" + totalBayar);

        sc.close();
    }
}
