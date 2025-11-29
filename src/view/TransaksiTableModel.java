package view;

import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Transaksi;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class TransaksiTableModel extends AbstractTableModel {
    private final String[] kolom = {"Tanggal", "Deskripsi", "Jenis", "Jumlah"};
    private List<Transaksi> data;
    private DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public TransaksiTableModel(List<Transaksi> data) {
        this.data = data;
    }
    
    private String formatRupiah(double value) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        DecimalFormat df = new DecimalFormat("#,###", symbols);
        return "Rp. " + df.format(value);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public String getColumnName(int column) {
        return kolom[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Transaksi t = data.get(rowIndex);
        switch (columnIndex) {
            case 0: return t.getTanggal().format(fmt);
            case 1: return t.getDeskripsi();
            case 2: return t.getJenis().toString();
            case 3: return formatRupiah(t.getJumlah());
            default: return "";
        }
    }
}
