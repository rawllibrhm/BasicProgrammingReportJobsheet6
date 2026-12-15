import java.util.Scanner;

public class StudiKasus225 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("================================================");
        System.out.println("   VERIFIKASI DANA PENGHARGAAN MAHASISWA 2026");
        System.out.println("================================================");

        System.out.print("Nama mahasiswa       : ");
        String nama = input.nextLine();

        System.out.print("Jenis kegiatan       : ");
        String jenis = input.nextLine().trim();

        String alasan;
        boolean memenuhiSyarat = false;

        if (jenis.equalsIgnoreCase("BELMAWA")
                || jenis.equalsIgnoreCase("BAKORMA")
                || jenis.equalsIgnoreCase("Mandiri")) {

            System.out.print("Peringkat (1/2/3, masukkan 0 jika tidak juara): ");
            int peringkat = input.nextInt();

            if (peringkat >= 1 && peringkat <= 3) {
                memenuhiSyarat = true;
                alasan = "Meraih peringkat " + peringkat + " pada kompetisi.";
            } else {
                alasan = "Tidak memenuhi syarat peringkat. Dana hanya diberikan kepada juara 1, 2, atau 3.";
            }

        } else if (jenis.equalsIgnoreCase("PKM")) {

            System.out.print("Status pendanaan PKM (1 = disetujui, 0 = tidak): ");
            int statusPendanaan = input.nextInt();

            if (statusPendanaan == 1) {
                memenuhiSyarat = true;
                alasan = "Proposal PKM disetujui untuk mendapatkan pendanaan.";
            } else {
                alasan = "Proposal PKM tidak disetujui untuk mendapatkan pendanaan.";
            }

        } else {
            alasan = "Jenis kegiatan tidak termasuk dalam ketentuan pemberian dana penghargaan.";
        }

        if (memenuhiSyarat) {
            System.out.print("Jumlah dokumen yang diunggah (0-4): ");
            int jumlahDokumen = input.nextInt();

            if (jumlahDokumen >= 4) {
                System.out.println("\nStatus dana : BERHAK MENERIMA DANA PENGHARGAAN");
                System.out.println("Alasan      : " + alasan);
                System.out.println("Dokumen     : Lengkap (4 dokumen).");
            } else if (jumlahDokumen >= 0) {
                int dokumenKurang = 4 - jumlahDokumen;
                System.out.println("\nStatus dana : TIDAK BERHAK MENERIMA DANA");
                System.out.println("Alasan      : Dokumen belum lengkap.");
                System.out.println("Dokumen     : " + jumlahDokumen + " dari 4 dokumen.");
                System.out.println("Kekurangan  : " + dokumenKurang + " dokumen.");
            } else {
                System.out.println("\nJumlah dokumen tidak valid. Masukkan angka 0 sampai 4.");
            }
        } else {
            System.out.println("\nStatus dana : TIDAK BERHAK MENERIMA DANA");
            System.out.println("Alasan      : " + alasan);
        }

        System.out.println("Mahasiswa   : " + nama);
        System.out.println("================================================");
        input.close();
    }
}
