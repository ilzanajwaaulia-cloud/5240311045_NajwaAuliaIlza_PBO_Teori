package penumpang;

import java.util.Scanner;

/**
 *
 * @author najwaauliailza
 */
public class mainjava {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data penumpang
        System.out.print("Masukkan Nama Penumpang : ");
        String nama = input.nextLine();

        System.out.print("Masukkan No Tiket       : ");
        String noTiket = input.nextLine();

        System.out.print("Jenis Penumpang (1.Reguler | 2.VIP) : ");
        int pilihan = input.nextInt();

        // Membuat objek penumpang
        PenumpangAbstrak penumpang;

        System.out.println("\n=== DATA PENUMPANG ===");

        if (pilihan == 1) {
            penumpang = new penumpangreguler(nama, noTiket);
            penumpang.tampilkanData("Reguler");
        } else {
            penumpang = new penumpangvip(nama, noTiket);
            penumpang.tampilkanData("VIP");
        }
    }
}
