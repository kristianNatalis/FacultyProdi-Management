package uts;
public class Prodi {
    private String kodeProdi;
    private String namaProdi;
    private String jenjangAkreditasi;
    private int jumlahMahasiswa;
    public Prodi(String kodeProdi, String namaProdi) {
        this.kodeProdi = kodeProdi;
        this.namaProdi = namaProdi;
    }
    public String getKodeProdi() {
        return kodeProdi;
    }
    public void setKodeProdi(String kodeProdi) {
        this.kodeProdi = kodeProdi;
    }
    public String getNamaProdi() {
        return namaProdi;
    }
    public void setNamaProdi(String namaProdi) {
        this.namaProdi = namaProdi;
    }
    public String getJenjangAkreditasi() {
        return jenjangAkreditasi;
    }
    public void setJenjangAkreditasi(String jenjangAkreditasi) {
        this.jenjangAkreditasi = jenjangAkreditasi;
    }
    public int getJumlahMahasiswa() {
        return jumlahMahasiswa;
    }
    public void setJumlahMahasiswa(int jumlahMahasiswa) {
        this.jumlahMahasiswa = jumlahMahasiswa;
    }
}
