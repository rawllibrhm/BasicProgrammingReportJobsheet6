import java.util.Scanner;

public class StudiKasus1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int HARGA_PER_CUP = 18000;
        final double PERSENTASE_DISKON = 0.10;

        int jumlahCup;
        int uangBayar;
        int totalHarga;
        int diskon = 0;
        int totalBayar;
        int kembalian;
        int kurang;

        System.out.print("Masukkan jumlah cup : ");
        jumlahCup = input.nextInt();

        System.out.print("Masukkan uang bayar : ");
        uangBayar = input.nextInt();

        if (jumlahCup <= 0 || uangBayar < 0) {
            System.out.println("Input tidak valid. Jumlah cup harus lebih dari 0 dan uang bayar tidak boleh negatif.");
        } else {
            totalHarga = jumlahCup * HARGA_PER_CUP;

            if (totalHarga >= 100000) {
                diskon = (int) (totalHarga * PERSENTASE_DISKON);
            }

            totalBayar = totalHarga - diskon;

            System.out.println("Total harga : Rp " + totalHarga);
            System.out.println("Diskon      : Rp " + diskon);
            System.out.println("Total bayar : Rp " + totalBayar);

            if (uangBayar >= totalBayar) {
                kembalian = uangBayar - totalBayar;
                System.out.println("Kembalian   : Rp " + kembalian);
            } else {
                kurang = totalBayar - uangBayar;
                System.out.println("Uang tidak cukup, kurang Rp " + kurang);
            }
        }

        input.close();
    }
}
