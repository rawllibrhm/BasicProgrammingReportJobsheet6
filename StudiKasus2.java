import java.util.Scanner;

public class StudiKasus2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String namaMahasiswa;
        String jenisKegiatan;

        System.out.print("Nama mahasiswa : ");
        namaMahasiswa = input.nextLine();

        System.out.print("Jenis kegiatan (BELMAWA/BAKORMA/MANDIRI/PKM/LAINNYA) : ");
        jenisKegiatan = input.nextLine().trim();

        if (jenisKegiatan.equalsIgnoreCase("BELMAWA")
                || jenisKegiatan.equalsIgnoreCase("BAKORMA")
                || jenisKegiatan.equalsIgnoreCase("MANDIRI")) {

            System.out.print("Peringkat juara (1, 2, 3, atau 0 jika bukan juara) : ");
            int peringkat = input.nextInt();

            if (peringkat >= 1 && peringkat <= 3) {
                System.out.print("Jumlah dokumen yang diunggah (0-4) : ");
                int jumlahDokumen = input.nextInt();

                if (jumlahDokumen >= 0 && jumlahDokumen <= 4) {
                    if (jumlahDokumen == 4) {
                        System.out.println("Status: Berhak menerima dana penghargaan.");
                        System.out.println("Alasan: Menang peringkat " + peringkat
                                + " dan seluruh dokumen telah lengkap.");
                    } else {
                        System.out.println("Status: Dokumen tidak lengkap (kurang "
                                + (4 - jumlahDokumen) + " dokumen). Dana penghargaan tidak diberikan.");
                    }
                } else {
                    System.out.println("Jumlah dokumen harus berada pada rentang 0-4.");
                }
            } else if (peringkat == 0) {
                System.out.println("Status: Tidak berhak menerima dana penghargaan.");
                System.out.println("Alasan: Dana hanya diberikan kepada pemenang peringkat 1, 2, atau 3.");
            } else {
                System.out.println("Peringkat tidak valid. Masukkan 1, 2, 3, atau 0.");
            }

        } else if (jenisKegiatan.equalsIgnoreCase("PKM")) {

            System.out.print("Status pendanaan PKM (1 = disetujui, 0 = tidak disetujui) : ");
            int statusPendanaan = input.nextInt();

            if (statusPendanaan == 1) {
                System.out.print("Jumlah dokumen yang diunggah (0-4) : ");
                int jumlahDokumen = input.nextInt();

                if (jumlahDokumen >= 0 && jumlahDokumen <= 4) {
                    if (jumlahDokumen == 4) {
                        System.out.println("Status: Berhak menerima dana penghargaan.");
                        System.out.println("Alasan: Proposal PKM disetujui untuk didanai dan seluruh dokumen lengkap.");
                    } else {
                        System.out.println("Status: Dokumen tidak lengkap (kurang "
                                + (4 - jumlahDokumen) + " dokumen). Dana penghargaan tidak diberikan.");
                    }
                } else {
                    System.out.println("Jumlah dokumen harus berada pada rentang 0-4.");
                }
            } else if (statusPendanaan == 0) {
                System.out.println("Status: Tidak berhak menerima dana penghargaan.");
                System.out.println("Alasan: Proposal PKM tidak disetujui untuk didanai.");
            } else {
                System.out.println("Status pendanaan tidak valid. Masukkan 1 atau 0.");
            }

        } else {
            System.out.println("Status: Tidak berhak menerima dana penghargaan.");
            System.out.println("Alasan: Jenis kegiatan tidak termasuk dalam ketentuan.");
        }

        input.close();
    }
}
