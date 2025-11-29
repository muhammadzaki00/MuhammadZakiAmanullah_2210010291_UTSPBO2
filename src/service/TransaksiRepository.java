package service;

import java.util.List;
import model.Transaksi;

public interface TransaksiRepository {
    void tambah(Transaksi t);
    void edit(int index, Transaksi tBaru);
    void hapus(int index);
    List<Transaksi> getSemua();

    double getTotalPemasukan();
    double getTotalPengeluaran();
    double getSaldo();
}