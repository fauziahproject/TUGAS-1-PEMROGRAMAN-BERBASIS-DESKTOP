import java.util.Scanner;

public class Main {

    // Method tampil menu
    public static void tampilMenu(Menu[] menu) {

        System.out.println("===== MENU MAKANAN =====");
        System.out.println("1. " + menu[0].nama + " = Rp" + menu[0].harga);
        System.out.println("2. " + menu[1].nama + " = Rp" + menu[1].harga);
        System.out.println("3. " + menu[2].nama + " = Rp" + menu[2].harga);
        System.out.println("4. " + menu[3].nama + " = Rp" + menu[3].harga);

        System.out.println("\n===== MENU MINUMAN =====");
        System.out.println("5. " + menu[4].nama + " = Rp" + menu[4].harga);
        System.out.println("6. " + menu[5].nama + " = Rp" + menu[5].harga);
        System.out.println("7. " + menu[6].nama + " = Rp" + menu[6].harga);
        System.out.println("8. " + menu[7].nama + " = Rp" + menu[7].harga);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Array menu
        Menu[] menu = {
            new Menu("Nasi Goreng", 25000, "Makanan"),
            new Menu("Mie Ayam", 20000, "Makanan"),
            new Menu("Ayam Bakar", 30000, "Makanan"),
            new Menu("Sate Ayam", 35000, "Makanan"),

            new Menu("Es Teh", 10000, "Minuman"),
            new Menu("Jus Alpukat", 15000, "Minuman"),
            new Menu("Kopi Hitam", 12000, "Minuman"),
            new Menu("Es Jeruk", 11000, "Minuman")
        };

        tampilMenu(menu);

        // Variabel pesanan
        String namaPesanan1 = "";
        String namaPesanan2 = "";

        int harga1 = 0;
        int harga2 = 0;

        int jumlah1;
        int jumlah2;

        int subtotal1;
        int subtotal2;

        // PESANAN 1
        System.out.print("\nPilih menu pertama : ");
        int pilih1 = input.nextInt();

        System.out.print("Jumlah pesanan : ");
        jumlah1 = input.nextInt();

        switch (pilih1) {

            case 1:
                namaPesanan1 = menu[0].nama;
                harga1 = menu[0].harga;
                break;

            case 2:
                namaPesanan1 = menu[1].nama;
                harga1 = menu[1].harga;
                break;

            case 3:
                namaPesanan1 = menu[2].nama;
                harga1 = menu[2].harga;
                break;

            case 4:
                namaPesanan1 = menu[3].nama;
                harga1 = menu[3].harga;
                break;

            case 5:
                namaPesanan1 = menu[4].nama;
                harga1 = menu[4].harga;
                break;

            case 6:
                namaPesanan1 = menu[5].nama;
                harga1 = menu[5].harga;
                break;

            case 7:
                namaPesanan1 = menu[6].nama;
                harga1 = menu[6].harga;
                break;

            case 8:
                namaPesanan1 = menu[7].nama;
                harga1 = menu[7].harga;
                break;

            default:
                System.out.println("Menu tidak tersedia");
        }

        // PESANAN 2
        System.out.print("\nPilih menu kedua : ");
        int pilih2 = input.nextInt();

        System.out.print("Jumlah pesanan : ");
        jumlah2 = input.nextInt();

        switch (pilih2) {

            case 1:
                namaPesanan2 = menu[0].nama;
                harga2 = menu[0].harga;
                break;

            case 2:
                namaPesanan2 = menu[1].nama;
                harga2 = menu[1].harga;
                break;

            case 3:
                namaPesanan2 = menu[2].nama;
                harga2 = menu[2].harga;
                break;

            case 4:
                namaPesanan2 = menu[3].nama;
                harga2 = menu[3].harga;
                break;

            case 5:
                namaPesanan2 = menu[4].nama;
                harga2 = menu[4].harga;
                break;

            case 6:
                namaPesanan2 = menu[5].nama;
                harga2 = menu[5].harga;
                break;

            case 7:
                namaPesanan2 = menu[6].nama;
                harga2 = menu[6].harga;
                break;

            case 8:
                namaPesanan2 = menu[7].nama;
                harga2 = menu[7].harga;
                break;

            default:
                System.out.println("Menu tidak tersedia");
        }

        // Hitung subtotal
        subtotal1 = harga1 * jumlah1;
        subtotal2 = harga2 * jumlah2;

        int total = subtotal1 + subtotal2;

        // Pajak
        double pajak = total * 0.10;

        // Biaya pelayanan
        int pelayanan = 20000;

        // Diskon
        double diskon = 0;

        // IF
        if (total > 100000) {
            diskon = total * 0.10;
        }

        // IF ELSE IF
        if (total > 100000) {
            System.out.println("\nAnda mendapat diskon 10%");
        } else if (total > 50000) {
            System.out.println("\nAnda mendapat promo minuman");
        } else {
            System.out.println("\nAnda tidak mendapat promo");
        }

        // NESTED IF
        if (total > 50000) {

            if (pilih1 >= 5 || pilih2 >= 5) {
                System.out.println("Promo Buy 1 Get 1 Minuman Aktif");
            }
        }

        double totalBayar = total + pajak + pelayanan - diskon;

        // CETAK STRUK
        System.out.println("\n========== STRUK ==========");

        System.out.println(namaPesanan1);
        System.out.println("Jumlah : " + jumlah1);
        System.out.println("Subtotal : Rp" + subtotal1);

        System.out.println();

        System.out.println(namaPesanan2);
        System.out.println("Jumlah : " + jumlah2);
        System.out.println("Subtotal : Rp" + subtotal2);

        System.out.println("\n===========================");
        System.out.println("Total : Rp" + total);
        System.out.println("Pajak 10% : Rp" + pajak);
        System.out.println("Biaya Pelayanan : Rp" + pelayanan);
        System.out.println("Diskon : Rp" + diskon);

        System.out.println("===========================");
        System.out.println("Total Bayar : Rp" + totalBayar);

        input.close();
    }
}