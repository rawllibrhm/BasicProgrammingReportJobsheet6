import java.util.Scanner;
import java.text.NumberFormat;
import java.util.Locale;

public class StudiKasus125 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

        final int HARGA_PER_CUP = 18000;
        final double DISKON = 0.10;

        System.out.println("======================================");
        System.out.println("       KEDAI KOPI SENJA");
        System.out.println("     Kopi Susu Gula Aren");
        System.out.println("======================================");

        System.out.print("Masukkan nama pelanggan : ");
        String nama = input.nextLine();

        System.out.print("Masukkan jumlah kopi    : ");
        int jumlahKopi = input.nextInt();

        if (jumlahKopi <= 0) {
            System.out.println("Jumlah kopi harus lebih dari 0.");
        } else {
            int subtotal = jumlahKopi * HARGA_PER_CUP;
            double potongan = 0;

            if (subtotal >= 100000) {
                potongan = subtotal * DISKON;
            }

            double totalBayar = subtotal - potongan;

            System.out.println("\n--------------- NOTA ----------------");
            System.out.println("Nama pelanggan : " + nama);
            System.out.println("Harga per cup  : " + rupiah.format(HARGA_PER_CUP));
            System.out.println("Jumlah kopi    : " + jumlahKopi);
            System.out.println("Subtotal       : " + rupiah.format(subtotal));
            System.out.println("Diskon         : " + rupiah.format(potongan));
            System.out.println("Total bayar    : " + rupiah.format(totalBayar));

            System.out.print("\nMasukkan uang pembayaran : Rp");
            double uangDibayar = input.nextDouble();

            if (uangDibayar >= totalBayar) {
                double kembalian = uangDibayar - totalBayar;
                System.out.println("Kembalian      : " + rupiah.format(kembalian));
                System.out.println("Status         : Pembayaran berhasil.");
            } else {
                double kekurangan = totalBayar - uangDibayar;
                System.out.println("Kekurangan     : " + rupiah.format(kekurangan));
                System.out.println("Status         : Uang pembayaran belum cukup.");
            }
            System.out.println("--------------------------------------");
        }

        input.close();
    }
}
