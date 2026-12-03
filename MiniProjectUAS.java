
import java.util.Scanner;

public class KalkulatorBankSampah {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int pilihan, jenis;
        double berat, tarif, hasil;
        double saldo = 0;

        do {
            System.out.println("   KALKULATOR TABUNGAN BANK SAMPAH");
            System.out.println("1. Tambah Tabungan");
            System.out.println("2. Lihat Saldo");
            System.out.println("3. Daftar Harga Sampah");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();

            switch (pilihan) {

                case 1:
                    System.out.println("\nJenis Sampah:");
                    System.out.println("1. Plastik");
                    System.out.println("2. Kertas");
                    System.out.println("3. Logam");
                    System.out.print("Pilih jenis sampah: ");

                    jenis = input.nextInt();

                    if (jenis == 1) {
                        tarif = 2000;
                    } else if (jenis == 2) {
                        tarif = 1500;
                    } else if (jenis == 3) {
                        tarif = 5000;
                    } else {
                        System.out.println(
                            "Jenis sampah tidak valid!");
                        break;
                    }

                    System.out.print(
                        "Masukkan berat sampah (kg): ");
                    berat = input.nextDouble();

                    if (berat > 0) {
                        hasil = berat * tarif;
                        saldo = saldo + hasil;

                        System.out.println("\nHasil Setoran");
                        System.out.println(
                            "Nilai setoran: Rp" + hasil);
                        System.out.println(
                            "Saldo terbaru: Rp" + saldo);
                    } else {
                        System.out.println(
                            "Berat harus lebih dari 0!");
                    }
                    break;

                case 2:
                    System.out.println("\nSaldo Tabungan");
                    System.out.println("Rp" + saldo);
                    break;

                case 3:
                    System.out.println("\nDaftar Harga Sampah");
                    System.out.println("Plastik : Rp2000/kg");
                    System.out.println("Kertas  : Rp1500/kg");
                    System.out.println("Logam   : Rp5000/kg");
                    break;

                case 4:
                    System.out.println(
                        "Terima kasih telah menggunakan program.");
                    break;

                default:
                    System.out.println(
                        "Pilihan menu tidak valid!");
            }

        } while (pilihan != 4);

        input.close();
    }
}
