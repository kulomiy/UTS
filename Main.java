import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Mahasiswa[] arrMhs = new Mahasiswa[3];
        arrMhs[0] = new Mahasiswa("22001", "Andi", "Teknik Informatika");
        arrMhs[1] = new Mahasiswa("22002", "Budi", "Teknik Informatika");
        arrMhs[2] = new Mahasiswa("22003", "Citra", "Sistem Informasi Bisnis");

        Buku[] arrBuku = new Buku[4];
        arrBuku[0] = new Buku("B001", "Algoritma", 2020);
        arrBuku[1] = new Buku("B002", "Basis Data", 2019);
        arrBuku[2] = new Buku("B003", "Pemrograman", 2021);
        arrBuku[3] = new Buku("B004", "Fisika", 2024);

        Peminjaman[] arrPinjam = new Peminjaman[5];
        arrPinjam[0] = new Peminjaman(arrMhs[0], arrBuku[0], 7);
        arrPinjam[1] = new Peminjaman(arrMhs[1], arrBuku[1], 3);
        arrPinjam[2] = new Peminjaman(arrMhs[2], arrBuku[2], 10);
        arrPinjam[3] = new Peminjaman(arrMhs[2], arrBuku[3], 6);
        arrPinjam[4] = new Peminjaman(arrMhs[0], arrBuku[1], 4);

        int menu;
        do {
            System.out.println("\n=== SISTEM PEMINJAMAN RUANG BACA JTI ===");
            System.out.println("1. Tampilkan Mahasiswa");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Tampilkan Peminjaman");
            System.out.println("4. Urutkan Berdasarkan Denda");
            System.out.println("5. Cari Berdasarkan NIM");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            menu = sc.nextInt();
            sc.nextLine(); 

            switch (menu) {
                case 1:
                    System.out.println("\nDaftar Mahasiswa:");
                    for (Mahasiswa m : arrMhs) {
                        m.tampilMahasiswa();
                    }
                    break;
                case 2:
                    System.out.println("\nDaftar Buku:");
                    for (Buku b : arrBuku) {
                        b.tampilBuku();
                    }
                    break;
                case 3:
                    System.out.println("\nData Peminjaman:");
                    for (Peminjaman p : arrPinjam) {
                        p.tampilPeminjaman();
                    }
                    break;
                case 4:
                    System.out.println("\nSetelah diurutkan (Denda terbesar):");
                    for (int i = 1; i < arrPinjam.length; i++) {
                        Peminjaman key = arrPinjam[i];
                        int j = i - 1;
                        while (j >= 0 && arrPinjam[j].denda < key.denda) {
                            arrPinjam[j + 1] = arrPinjam[j];
                            j = j - 1;
                        }
                        arrPinjam[j + 1] = key;
                    }
                    for (Peminjaman p : arrPinjam) {
                        p.tampilPeminjaman();
                    }
                    break;
                case 5:
                    System.out.print("\nMasukkan NIM: ");
                    String cariNIM = sc.nextLine();

                    for (int i = 0; i < arrPinjam.length - 1; i++) {
                        for (int j = 0; j < arrPinjam.length - 1 - i; j++) {
                            if (arrPinjam[j].mhs.nim.compareTo(arrPinjam[j + 1].mhs.nim) > 0) {
                                Peminjaman temp = arrPinjam[j];
                                arrPinjam[j] = arrPinjam[j + 1];
                                arrPinjam[j + 1] = temp;
                            }
                        }
                    }

                    int kiri = 0;
                    int kanan = arrPinjam.length - 1;
                    boolean ditemukan = false;

                    while (kiri <= kanan) {
                        int tengah = kiri + (kanan - kiri) / 2;
                        int hasilBanding = arrPinjam[tengah].mhs.nim.compareTo(cariNIM);

                        if (hasilBanding == 0) {
                            ditemukan = true;
                            
                            int batasKiri = tengah;
                            while (batasKiri > 0 && arrPinjam[batasKiri - 1].mhs.nim.equals(cariNIM)) {
                                batasKiri--;
                            }
                            
                            int batasKanan = tengah;
                            while (batasKanan < arrPinjam.length - 1 && arrPinjam[batasKanan + 1].mhs.nim.equals(cariNIM)) {
                                batasKanan++;
                            }

                            for (int i = batasKiri; i <= batasKanan; i++) {
                                arrPinjam[i].tampilPeminjaman();
                            }
                            break;
                            
                        } else if (hasilBanding < 0) {
                            kiri = tengah + 1;
                        } else {
                            kanan = tengah - 1;
                        }
                    }

                    if (!ditemukan) {
                        System.out.println("Data peminjaman dengan NIM " + cariNIM + " tidak ditemukan.");
                    }
                    break;
                case 0:
                    System.out.println("Terima kasih telah menggunakan sistem ini!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid, silakan coba lagi.");
            }
        } while (menu != 0);
        
        sc.close(); 
    }
}