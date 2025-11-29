/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.util.List;
import model.Transaksi;

public class TransaksiRepository {
    public abstract void tambah(Transaksi t);
    public abstract void update(int index, Transaksi tBaru);
    public abstract void hapus(int index);
    public abstract List<Transaksi> getSemua();

    public double getTotalPemasukan() {
        return getSemua().stream()
            .filter(t -> t.getJenis().toString().equals("PEMASUKAN"))
            .mapToDouble(t -> t.getJumlah())
            .sum();
    }

    public double getTotalPengeluaran() {
        return getSemua().stream()
            .filter(t -> t.getJenis().toString().equals("PENGELUARAN"))
            .mapToDouble(t -> t.getJumlah())
            .sum();
    }

    public double getSaldo() {
        return getTotalPemasukan() - getTotalPengeluaran();
    }
}
