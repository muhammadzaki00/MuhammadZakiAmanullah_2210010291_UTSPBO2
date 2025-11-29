/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.util.ArrayList;
import java.util.List;
import model.Transaksi;

public class ArrayListTransaksiRepository extends TransaksiRepository {
     private List<Transaksi> data = new ArrayList<>();

    @Override
    public void tambah(Transaksi t) {
        data.add(t);
    }

    @Override
    public void update(int index, Transaksi tBaru) {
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
}
