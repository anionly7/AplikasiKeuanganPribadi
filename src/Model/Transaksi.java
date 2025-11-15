package Model;

import java.util.Date;

public class Transaksi {
    //membuat atribut untuk tabel transaksi
    private int id;
    private Date tanggal;
    private String jenis;
    private String kategori;
    private String keterangan;
    private double jumlah;

    //construktor lengkap untuk membuat objek transaksi
    public Transaksi(int id, Date tanggal, String jenis, String kategori, String keterangan, double jumlah) {
        this.id = id;
        this.tanggal = tanggal;
        this.jenis = jenis;
        this.kategori = kategori;
        this.keterangan = keterangan;
        this.jumlah = jumlah;
    }
    //constructor kosong
    public Transaksi() {
    }

    //mengambil nilai ID transaksi
    public int getId() {
        return id;
    }
    //menetapkan nilai ID
    public void setId(int id) {
        this.id = id;
    }
    //mengambil tanggal transaksi
    public Date getTanggal() {
        return tanggal;
    }
    //menetapkan tanggal transaksi
    public void setTanggal(Date tanggal) {
        this.tanggal = tanggal;
    }
    //mengambil jenis transaksi
    public String getJenis() {
        return jenis;
    }
    //menetapkan jenis transaksi
    public void setJenis(String jenis) {
        this.jenis = jenis;
    }
    //mengambil katergori transaksi
    public String getKategori() {
        return kategori;
    }
    //menetapkan kategori transaksi
    public void setKategori(String kategori) {
        this.kategori = kategori;
    }
    //mengambil keterangan transaksi
    public String getKeterangan() {
        return keterangan;
    }
    //menetapkan keterangan transaksi
    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }
    //mengambil nilai jumlah transaksi
    public double getJumlah() {
        return jumlah;
    }
    //menetapkan nilai jumlah transaksi
    public void setJumlah(double jumlah) {
        this.jumlah = jumlah;
    }

   
}
