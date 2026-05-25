package uts;

public class Fakultas {

    private String kodeFakultas;
    private String namaFakultas;
    private Prodi[] daftarProdi;
    public Fakultas(String kodeFakultas, String namaFakultas) {
        this.kodeFakultas = kodeFakultas;
        this.namaFakultas = namaFakultas;
    }
    public String getKodeFakultas() {
        return kodeFakultas;
    }
    public void setKodeFakultas(String kodeFakultas) {
        this.kodeFakultas = kodeFakultas;
    }
    public String getNamaFakultas() {
        return namaFakultas;
    }
    public void setNamaFakultas(String namaFakultas) {
        this.namaFakultas = namaFakultas;
    }
    public Prodi[] getDaftarProdi() {
        return daftarProdi;
    }
    public void setDaftarProdi(Prodi[] daftarProdi) {
        this.daftarProdi = daftarProdi;
    }
    public void tampilkanSemuaProdi() {
        System.out.println();
        System.out.println("======================================================");
        System.out.println("         INFORMASI FAKULTAS DAN PRODI");
        System.out.println("======================================================");
        System.out.println("Fakultas : " + namaFakultas + " (Kode: " + kodeFakultas + ")");
        System.out.println();
        System.out.println("Daftar Prodi:");
        System.out.println("------------------------------------------------------");
        System.out.println("Kode Prodi  | Nama Prodi           | Akreditasi | Mhs");
        System.out.println("------------------------------------------------------");
        for (int i = 0; i < daftarProdi.length; i++) {
            System.out.println(daftarProdi[i].getKodeProdi() + "\t    | "
                    + daftarProdi[i].getNamaProdi() + "\t       | "
                    + daftarProdi[i].getJenjangAkreditasi() + "\t    | "
                    + daftarProdi[i].getJumlahMahasiswa());
        }
        System.out.println("------------------------------------------------------");
    }
    public void cariProdiByAkreditasi(String akreditasi) {
        System.out.println();
        System.out.println("Prodi dengan Akreditasi " + akreditasi + ":");
        System.out.println("------------------------------------------------------");
        System.out.println("Kode Prodi  | Nama Prodi           | Akreditasi | Mhs");
        System.out.println("------------------------------------------------------");
        boolean ditemukan = false;
        for (int i = 0; i < daftarProdi.length; i++) {
            if (daftarProdi[i].getJenjangAkreditasi().equalsIgnoreCase(akreditasi)) {
                System.out.println(daftarProdi[i].getKodeProdi() + "\t    | "
                        + daftarProdi[i].getNamaProdi() + "\t       | "
                        + daftarProdi[i].getJenjangAkreditasi() + "\t    | "
                        + daftarProdi[i].getJumlahMahasiswa());
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            System.out.println("Tidak ada prodi dengan akreditasi " + akreditasi);
        }
        System.out.println("------------------------------------------------------");
    }
    public double hitungRataRataMahasiswa() {
        int total = 0;
        for (int i = 0; i < daftarProdi.length; i++) {
            total += daftarProdi[i].getJumlahMahasiswa();
        }
        return (double) total / daftarProdi.length;
    }
}
