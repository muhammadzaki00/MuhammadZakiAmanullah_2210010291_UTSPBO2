package service;

import java.util.ArrayList;
import java.util.List;
import model.Transaksi;
import model.JenisTransaksi;

public class ArrayListTransaksiRepository implements TransaksiRepository {

    private List<Transaksi> data = new ArrayList<>();

    @Override
    public void tambah(Transaksi t) {
        data.add(t);
    }

    @Override
    public void edit(int index, Transaksi tBaru) {
        data.set(index, tBaru);
    }

    @Override
    public void hapus(int index) {
        data.remove(index);
    }

    @Override
    public List<Transaksi> getSemua() {
        return data;
    }

    @Override
    public double getTotalPemasukan() {
        return data.stream()
            .filter(t -> t.getJenis() == JenisTransaksi.PEMASUKAN)
            .mapToDouble(Transaksi::getJumlah)
            .sum();
    }

    @Override
    public double getTotalPengeluaran() {
        return data.stream()
            .filter(t -> t.getJenis() == JenisTransaksi.PENGELUARAN)
            .mapToDouble(Transaksi::getJumlah)
            .sum();
    }

    @Override
    public double getSaldo() {
        return getTotalPemasukan() - getTotalPengeluaran();
    }
}