package model;

public class Mahasiswa {
    private String nim;
    private String nama;
    private String prodi;
    private double ipk;

    public Mahasiswa(String nim, String nama, String prodi, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.prodi = prodi;
        this.ipk = ipk;
    }

    public String getNim()   { return nim; }
    public String getNama()  { return nama; }
    public String getProdi() { return prodi; }
    public double getIpk()   { return ipk; }

    public void setNim(String nim)     { this.nim = nim; }
    public void setNama(String nama)   { this.nama = nama; }
    public void setProdi(String prodi) { this.prodi = prodi; }
    public void setIpk(double ipk)     { this.ipk = ipk; }

    // Tugas 9.1
    public String getPredikat() {
        if (ipk >= 3.51) return "Cumlaude";
        if (ipk >= 3.00) return "Sangat Memuaskan";
        return "Memuaskan";
    }
}
