import java.util.Scanner;

public class GudangBarang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] kode = new String[100];
        String[] nama = new String[100];
        int[] stok = new int[100];
        int jumlahData = 0;
        int pilihan;

        do {
            System.out.println("\n=== MENU GUDANG BARANG ===");
            System.out.println("1. Tambah Barang");
            System.out.println("2. Lihat Barang");
            System.out.println("3. Update Stok");
            System.out.println("4. Hapus Barang");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Nama Barang : ");
                    kode[jumlahData] = input.nextLine();
                    System.out.print("Kode Barang : ");
                    nama[jumlahData] = input.nextLine();
                    System.out.print("Stok Barang : ");
                    stok[jumlahData] = input.nextInt();
                    jumlahData++;
                    System.out.println("Barang berhasil ditambahkan!");
                    break;

                case 2:
                    System.out.println("\n=== DATA BARANG GUDANG ===");
                    for (int i = 0; i < jumlahData; i++) {
                        System.out.println((i + 1) + ". " +
                                kode[i] + " | " +
                                nama[i] + " | Stok: " + stok[i]);
                    }
                    break;

                case 3:
                    System.out.print("Pilih nomor barang: ");
                    int update = input.nextInt() - 1;
                    System.out.print("Stok baru: ");
                    stok[update] = input.nextInt();
                    System.out.println("Stok berhasil diupdate!");
                    break;

                case 4:
                    System.out.print("Pilih nomor barang yang dihapus: ");
                    int hapus = input.nextInt() - 1;
                    for (int i = hapus; i < jumlahData - 1; i++) {
                        kode[i] = kode[i + 1];
                        nama[i] = nama[i + 1];
                        stok[i] = stok[i + 1];
                    }
                    jumlahData--;
                    System.out.println("Barang berhasil dihapus!");
                    break;

                case 5:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Menu tidak tersedia!");
            }
        } while (pilihan != 5);
    }
}
