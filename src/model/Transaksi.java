/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.time.LocalDate;

public class Transaksi {
    private String deskripsi;
    private double jumlah;
    private JenisTransaksi jenis;
    private LocalDate tanggal;

    public Transaksi(String deskripsi, double jumlah, JenisTransaksi jenis, LocalDate tanggal) {
        this.deskripsi = deskripsi;
        this.jumlah = jumlah;
        this.jenis = jenis;
        this.tanggal = tanggal;
    }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }

    public double getJumlah() { return jumlah; }
    public void setJumlah(double jumlah) { this.jumlah = jumlah; }

    public JenisTransaksi getJenis() { return jenis; }
    public void setJenis(JenisTransaksi jenis) { this.jenis = jenis; }

    public LocalDate getTanggal() { return tanggal; }
    public void setTanggal(LocalDate tanggal) { this.tanggal = tanggal; }
}
