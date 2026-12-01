import java.util.Scanner;

public class KalkulatorDosisMedis {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String pasien;
        double bb, crcl;
        String alergi, ulang;
        double dosis;
        String status;
        int total_pasien;
        int total_ditolak;

        total_pasien = 0;
        total_ditolak = 0;
        ulang = "Y";

        System.out.println("====================================================");
        System.out.println("   SISTEM KALKULATOR DOSIS & SKORING RISIKO OBAT    ");
        System.out.println("====================================================");

        while (ulang.equalsIgnoreCase("Y")) {
            System.out.println("\n--- INPUT DATA PASIEN ---");

            System.out.print("Nama Pasien               : ");
            pasien = input.nextLine();

            System.out.print("Berat Badan (kg)          : ");
            bb = input.nextDouble();

            System.out.print("CrCl / Fungsi Ginjal (mL) : ");
            crcl = input.nextDouble();
            input.nextLine(); 

            System.out.print("Riwayat Alergi (Y/N)      : ");
            alergi = input.nextLine();

            dosis = bb * 10;

            if (alergi.equalsIgnoreCase("Y")) {
                // Kondisi 1: Pasien memiliki riwayat alergi -> Kontraindikasi
                dosis = 0;
                status = "DITOLAK (Kontraindikasi Alergi)";
                total_ditolak = total_ditolak + 1;
            } else {
                // Kondisi 2: Tidak alergi -> Evaluasi fungsi ginjal (CrCl)
                if (crcl < 50) {
                    // Penurunan fungsi ginjal -> Pemotongan dosis 50%
                    dosis = dosis * 0.5;
                    status = "Dosis Disesuaikan (Risiko Ginjal)";
                } else {
                    // Fungsi ginjal normal -> 100% dosis standar
                    status = "Dosis Standar (Normal)";
                }
            }

            total_pasien = total_pasien + 1;

            System.out.println("\n--- HASIL EVALUASI RESEP ---");
            System.out.println("Nama Pasien      : " + pasien);
            System.out.println("Dosis Akhir Obat : " + dosis + " mg");
            System.out.println("Status Evaluasi  : " + status);

            System.out.print("\nInput pasien lain? (Y/N): ");
            ulang = input.nextLine();
        }

        System.out.println("\n====================================================");
        System.out.println("=== REKAPITULASI RESEP FARMASI ===");
        System.out.println("Total Pasien Diproses     : " + total_pasien);
        System.out.println("Total Resep Ditolak       : " + total_ditolak);
        System.out.println("====================================================");

        input.close();
    }
}
