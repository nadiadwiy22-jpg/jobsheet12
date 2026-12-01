public class HitungBalok16 {

    // Luas persegi panjang
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    // Volume balok (memanggil hitungLuas)
    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    // Luas permukaan balok (memanggil hitungLuas 3 kali)
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        int[][] balok = { {4, 3, 5}, {2, 2, 2}, {10, 5, 3} };

        for (int i = 0; i < balok.length; i++) {
            int p = balok[i][0];
            int l = balok[i][1];
            int t = balok[i][2];

            System.out.println("Balok " + (i + 1) + " (" + p + "x" + l + "x" + t + ")");
            System.out.println("  Luas permukaan: " + hitungLuasPermukaanBalok(p, l, t));
            System.out.println("  Volume        : " + hitungVolume(t, p, l));
        }
    }
}