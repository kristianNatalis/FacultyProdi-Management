package uts;
import java.util.Scanner;
public class KelolaFakultas {
    public static void main(String[] args) {
        Scanner moon = new Scanner(System.in);
        System.out.print("Masukkan jumlah prodi: ");
        int jumlahProdi = Integer.parseInt(moon.nextLine());
        Prodi[] daftarProdi = new Prodi[jumlahProdi];
        for (int i = 0; i < jumlahProdi; i++) {
            System.out.println("\nMasukkan data prodi " + (i + 1) + ":");
            System.out.print("  Kode Prodi       : ");
            String kode = moon.nextLine();
            System.out.print("  Nama Prodi       : ");
            String nama = moon.nextLine();
            System.out.print("  Akreditasi       : ");
            String akreditasi = moon.nextLine();
            System.out.print("  Jumlah Mahasiswa : ");
            int jumlahMhs = Integer.parseInt(moon.nextLine());
            daftarProdi[i] = new Prodi(kode, nama);
            daftarProdi[i].setJenjangAkreditasi(akreditasi);
            daftarProdi[i].setJumlahMahasiswa(jumlahMhs);
        }
        System.out.println("\nMasukkan data fakultas:");
        System.out.print("  Kode Fakultas : ");
        String kodeFak = moon.nextLine();
        System.out.print("  Nama Fakultas : ");
        String namaFak = moon.nextLine();
        Fakultas fak = new Fakultas(kodeFak, namaFak);
        fak.setDaftarProdi(daftarProdi);
        fak.tampilkanSemuaProdi();
        fak.cariProdiByAkreditasi("A");
        System.out.println();
        System.out.println("Rata-rata Jumlah Mahasiswa: " + fak.hitungRataRataMahasiswa());
        System.out.println("======================================================"); 
    }
}