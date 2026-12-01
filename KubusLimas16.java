import java.util.Scanner;

public class KubusLimas16 {
    static int luasPersegi(int s) {
        return s * s;
    }

    static int volumeKubus(int s) {
        return s * s * s;
    }

    static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);              // memanggil luasPersegi
    }

    static double volumeLimasPersegi(int s, int t) {
        return luasPersegi(s) * t / 3.0;        // 3.0 agar pembagian tidak terpotong
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("===== MENU PERHITUNGAN =====");
            System.out.println("1. Luas persegi");
            System.out.println("2. Volume kubus");
            System.out.println("3. Luas permukaan kubus");
            System.out.println("4. Volume limas persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1: {
                    System.out.print("Sisi: ");
                    int s = sc.nextInt();
                    System.out.println("Luas persegi = " + luasPersegi(s));
                    break;
                }
                case 2: {
                    System.out.print("Sisi: ");
                    int s = sc.nextInt();
                    System.out.println("Volume kubus = " + volumeKubus(s));
                    break;
                }
                case 3: {
                    System.out.print("Sisi: ");
                    int s = sc.nextInt();
                    System.out.println("Luas permukaan kubus = " + luasPermukaanKubus(s));
                    break;
                }
                case 4: {
                    System.out.print("Sisi alas: ");
                    int s = sc.nextInt();
                    System.out.print("Tinggi: ");
                    int t = sc.nextInt();
                    System.out.printf("Volume limas persegi = %.2f%n", volumeLimasPersegi(s, t));
                    break;
                }
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak tersedia");
            }
        } while (pilihan != 0);

        sc.close();
    }
}