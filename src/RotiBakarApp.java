import java.util.Scanner;

public class RotiBakarApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM NOTA PEMESANAN ROTI BAKAR ===");
        System.out.println("Menu Rasa Roti Bakar:");
        System.out.println("1. Vanila  - Rp 10.000");
        System.out.println("2. Coklat  - Rp 12.000");
        System.out.println("3. Kacang  - Rp 11.000");
        System.out.println("4. manis   - Rp 13.000");
        System.out.println("-----------------------------------------");

        System.out.print("Pilih rasa (1/2/3/4): ");
        int pilihan = input.nextInt();

        System.out.print("Masukkan jumlah pesanan: ");
        int jumlah = input.nextInt();

        String rasa = "";
        int harga = 0;

        switch (pilihan) {
            case 1 -> {
                rasa = "Vanila";
                harga = 10000;
            }
            case 2 -> {
                rasa = "Coklat";
                harga = 12000;
            }
            case 3 -> {
                rasa = "Kacang";
                harga = 11000;
            }
            case 4 -> {
                rasa = "manis";
                harga = 13000;
            }
            default -> {
                System.out.println("Pilihan tidak valid!");
                System.exit(0);
            }
        }

        int total = harga * jumlah;

        System.out.println("\n===== NOTA PEMESANAN =====");
        System.out.println("Rasa Roti Bakar : " + rasa);
        System.out.println("Harga Satuan    : Rp " + harga);
        System.out.println("Jumlah Pesanan  : " + jumlah);
        System.out.println("---------------------------");
        System.out.println("Total Bayar     : Rp " + total);
        System.out.println("===========================");
        System.out.println("Terima kasih sudah memesan!");

        input.close();
    }
}
