/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Cursor;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.time.LocalDate;
import java.time.ZoneId;

import model.Transaksi;
import model.JenisTransaksi;
import service.TransaksiRepository;
import service.ArrayListTransaksiRepository;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;


public class KeuanganPribadiFrame extends javax.swing.JFrame {
    
    private TransaksiRepository repo;
    private TransaksiTableModel tableModel;

    public KeuanganPribadiFrame() {
         initComponents();
         // ---------------------------------------------------
        //  SPACING ANTAR PANEL
        // ---------------------------------------------------
        panelTable.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelBottom.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        // ---------------------------------------------------
        //  LAYOUT PANEL BAWAH (RINGKASAN + TOMBOL EXPORT)
        // ---------------------------------------------------
        panelBottom.setLayout(new BorderLayout(10, 10));
        panelBottom.setBorder(BorderFactory.createEmptyBorder(5, 10, 20, 30));

        // panel ringkasan di kiri
        panelRingkasan.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelRingkasan.setPreferredSize(new Dimension(600, 80));

        lblTotalMasuk.setPreferredSize(new Dimension(550, 25));
        lblTotalKeluar.setPreferredSize(new Dimension(550, 25));
        lblTotalSaldo.setPreferredSize(new Dimension(550, 25));

        panelBottom.add(panelRingkasan, BorderLayout.WEST);

        // panel export di kanan
        panelExport.setLayout(new BoxLayout(panelExport, BoxLayout.Y_AXIS));
    
        panelExport.setPreferredSize(new Dimension(250, 140));
        
        btnExportExc.setPreferredSize(new Dimension(200, 35));
        btnExportPDF.setPreferredSize(new Dimension(200, 35));
        btnImport.setPreferredSize(new Dimension(200, 35));


        btnExportExc.setAlignmentX(Component.RIGHT_ALIGNMENT);
        btnExportPDF.setAlignmentX(Component.RIGHT_ALIGNMENT);
        btnImport.setAlignmentX(Component.RIGHT_ALIGNMENT);

        // clear dulu isi panelExport (jaga-jaga kalau NetBeans pernah isi)
        panelExport.removeAll();
        panelExport.add(btnExportExc);
        panelExport.add(Box.createVerticalStrut(5));
        panelExport.add(btnExportPDF);
        panelExport.add(Box.createVerticalStrut(5));
        panelExport.add(btnImport);

        panelBottom.add(panelExport, BorderLayout.EAST);

        // ukuran minimal window
        this.setMinimumSize(new Dimension(900, 700));

        // ---------------------------------------------------
        //  UI MODERN PREMIUM
        // ---------------------------------------------------
        getContentPane().setBackground(new Color(245, 246, 250));
        panelHeader.setBackground(new Color(245, 246, 250));

        panelInput.setBackground(Color.white);
        panelTable.setBackground(Color.white);
        panelBottom.setBackground(Color.white);
        panelRingkasan.setBackground(Color.white);
        panelExport.setBackground(Color.white);

        // judul besar
        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 28));
        jLabel1.setForeground(new Color(45, 45, 45));
        jLabel1.putClientProperty("keepFont", true);

        // apply font global (kecuali komponen yg pakai keepFont)
        applyFont(this.getContentPane(), new Font("Segoe UI", Font.PLAIN, 14));

        // text field rounded
        setRoundedField(txtDeskInput);
        setRoundedField(txtJumlahUang);

        // tombol-tombol
        setButtonStyle(btnTambah, new Color(0, 172, 79));
        setHoverEffect(btnTambah, new Color(0, 172, 79));

        setButtonStyle(btnEdit, new Color(255, 153, 0));
        setHoverEffect(btnEdit, new Color(255, 153, 0));

        setButtonStyle(btnHapus, new Color(220, 53, 69));
        setHoverEffect(btnHapus, new Color(220, 53, 69));

        setButtonStyle(btnExportExc, new Color(0, 120, 215));
        setHoverEffect(btnExportExc, new Color(0, 120, 215));

        setButtonStyle(btnExportPDF, new Color(123, 31, 162));
        setHoverEffect(btnExportPDF, new Color(123, 31, 162));

        setButtonStyle(btnImport, new Color(55, 58, 64));
        setHoverEffect(btnImport, new Color(55, 58, 64));

        // tabel
        tblTransaksi.setRowHeight(28);
        tblTransaksi.setShowVerticalLines(false);
        tblTransaksi.setShowHorizontalLines(false);
        tblTransaksi.setIntercellSpacing(new Dimension(0, 0));
        tblTransaksi.setBackground(Color.white);
        tblTransaksi.setSelectionBackground(new Color(230, 242, 255));
        tblTransaksi.setSelectionForeground(Color.black);

        tblTransaksi.getTableHeader().setBackground(new Color(245, 245, 245));
        tblTransaksi.getTableHeader().setForeground(new Color(60, 60, 60));
        tblTransaksi.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        // zebra row
        tblTransaksi.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {

                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? new Color(255, 255, 255) : new Color(245, 245, 245));
                } else {
                    c.setBackground(new Color(186, 215, 255));
                }
                return c;
            }
        });

        // ---------------------------------------------------
        //  REPO & TABLE MODEL
        // ---------------------------------------------------
        repo = new ArrayListTransaksiRepository();
        tableModel = new TransaksiTableModel(repo.getSemua());
        tblTransaksi.setModel(tableModel);

        cbJenis.setModel(new DefaultComboBoxModel<>(new String[]{"PEMASUKAN", "PENGELUARAN"}));

        // event pilih baris tabel
        tblTransaksi.getSelectionModel().addListSelectionListener(e -> {
            int row = tblTransaksi.getSelectedRow();
            if (row >= 0) {
                Transaksi t = repo.getSemua().get(row);
                txtDeskInput.setText(t.getDeskripsi());
                txtJumlahUang.setText(formatNumber(t.getJumlah()));
                cbJenis.setSelectedItem(t.getJenis().toString());
                dateMasuk.setDate(java.sql.Date.valueOf(t.getTanggal()));
            }
        });

        // format rupiah realtime
        txtJumlahUang.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                formatTextFieldRupiah();
            }
        });

        updateRingkasan();
    }

    // ===========================================================
    //                     STYLING METHOD
    // ===========================================================
    private void applyFont(Container container, Font font) {
        for (Component component : container.getComponents()) {

            if (!(component instanceof JLabel && ((JLabel) component).getClientProperty("keepFont") != null)) {
                component.setFont(font);
            }

            if (component instanceof Container) {
                applyFont((Container) component, font);
            }
        }
    }

    private void setRoundedField(JTextField field) {
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210), 1, true),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        field.setBackground(new Color(252, 252, 252));
    }

    private void setButtonStyle(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.white);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void setHoverEffect(JButton btn, Color color) {
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(color.darker());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(color);
            }
        });
    }

    // ===========================================================
    //                     LOGIKA APLIKASI
    // ===========================================================
    private void tambahTransaksi() {
        try {
            String desk = txtDeskInput.getText();
            double jumlah = Double.parseDouble(
                    txtJumlahUang.getText().replace(".", "").replace(",", "")
            );
            JenisTransaksi jenis = JenisTransaksi.valueOf(cbJenis.getSelectedItem().toString());
            LocalDate tanggal = dateMasuk.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

            Transaksi t = new Transaksi(desk, jumlah, jenis, tanggal);
            repo.tambah(t);

            tableModel.fireTableDataChanged();
            updateRingkasan();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Data tidak valid!");
        }
    }

    private void hapusTransaksi() {
        int row = tblTransaksi.getSelectedRow();
        if (row >= 0) {
            repo.hapus(row);
            tableModel.fireTableDataChanged();
            updateRingkasan();
        }
    }

    private void ubahTransaksi() {
        int row = tblTransaksi.getSelectedRow();
        if (row >= 0) {
            try {
                String desk = txtDeskInput.getText();
                double jumlah = Double.parseDouble(
                        txtJumlahUang.getText().replace(".", "").replace(",", "")
                );
                JenisTransaksi jenis = JenisTransaksi.valueOf(cbJenis.getSelectedItem().toString());
                LocalDate tanggal = dateMasuk.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

                Transaksi t = new Transaksi(desk, jumlah, jenis, tanggal);
                repo.edit(row, t);

                tableModel.fireTableDataChanged();
                updateRingkasan();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Input tidak valid!");
            }
        }
    }

    private void updateRingkasan() {
        lblTotalMasuk.setText("Total Pemasukan  : " + formatRupiah(repo.getTotalPemasukan()));
        lblTotalKeluar.setText("Total Pengeluaran : " + formatRupiah(repo.getTotalPengeluaran()));
        lblTotalSaldo.setText("Saldo : " + formatRupiah(repo.getSaldo()));
    }

    private void formatTextFieldRupiah() {
        try {
            String text = txtJumlahUang.getText().replace(".", "").replace(",", "");
            double value = Double.parseDouble(text);
            txtJumlahUang.setText(formatNumber(value));
        } catch (Exception e) {
        }
    }

    private String formatNumber(double value) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator('.');
        DecimalFormat df = new DecimalFormat("#,###", symbols);
        return df.format(value);
    }

    private String formatRupiah(double value) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        DecimalFormat df = new DecimalFormat("#,###", symbols);
        return "Rp. " + df.format(value);
    }

    private void exportExcel() {
        try {

            org.apache.poi.ss.usermodel.Workbook wb = new org.apache.poi.xssf.usermodel.XSSFWorkbook();
            org.apache.poi.ss.usermodel.Sheet sheet = wb.createSheet("Data Keuangan");

            org.apache.poi.ss.usermodel.Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Tanggal");
            header.createCell(1).setCellValue("Deskripsi");
            header.createCell(2).setCellValue("Jenis");
            header.createCell(3).setCellValue("Jumlah");

            org.apache.poi.ss.usermodel.CellStyle styleNum = wb.createCellStyle();
            styleNum.setDataFormat(wb.createDataFormat().getFormat("#,##0"));

            List<Transaksi> list = repo.getSemua();

            for (int i = 0; i < list.size(); i++) {
                Transaksi t = list.get(i);
                org.apache.poi.ss.usermodel.Row row = sheet.createRow(i + 1);

                row.createCell(0).setCellValue(t.getTanggal().toString());
                row.createCell(1).setCellValue(t.getDeskripsi());
                row.createCell(2).setCellValue(t.getJenis().toString());

                org.apache.poi.ss.usermodel.Cell cellJumlah = row.createCell(3);
                cellJumlah.setCellValue(t.getJumlah());
                cellJumlah.setCellStyle(styleNum);
            }

            for (int i = 0; i < 4; i++) {
                sheet.autoSizeColumn(i);
            }

            java.io.FileOutputStream out = new java.io.FileOutputStream("Keuangan.xlsx");
            wb.write(out);
            out.close();
            wb.close();

            javax.swing.JOptionPane.showMessageDialog(this, "Excel berhasil dibuat!");

        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this, "Error export: " + e.getMessage());
        }
    }

    private void exportPDF() {
        try {
            com.itextpdf.text.Document document = new com.itextpdf.text.Document();
            com.itextpdf.text.pdf.PdfWriter.getInstance(document, new java.io.FileOutputStream("Keuangan.pdf"));
            document.open();

            com.itextpdf.text.Font titleFont = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 16, com.itextpdf.text.Font.BOLD);
            com.itextpdf.text.Paragraph title = new com.itextpdf.text.Paragraph("Laporan Keuangan Pribadi", titleFont);
            title.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            document.add(title);
            document.add(new com.itextpdf.text.Paragraph(" "));

            com.itextpdf.text.pdf.PdfPTable table = new com.itextpdf.text.pdf.PdfPTable(4);
            table.setWidthPercentage(100);

            table.addCell("Tanggal");
            table.addCell("Deskripsi");
            table.addCell("Jenis");
            table.addCell("Jumlah (Rp)");

            for (Transaksi t : repo.getSemua()) {
                table.addCell(t.getTanggal().toString());
                table.addCell(t.getDeskripsi());
                table.addCell(t.getJenis().toString());
                table.addCell(formatRupiah(t.getJumlah()));
            }

            document.add(table);
            document.add(new com.itextpdf.text.Paragraph(" "));
            document.add(new com.itextpdf.text.Paragraph("Total Pemasukan : " + formatRupiah(repo.getTotalPemasukan())));
            document.add(new com.itextpdf.text.Paragraph("Total Pengeluaran : " + formatRupiah(repo.getTotalPengeluaran())));
            document.add(new com.itextpdf.text.Paragraph("Saldo Akhir : " + formatRupiah(repo.getSaldo())));

            document.close();
            JOptionPane.showMessageDialog(this, "PDF berhasil dibuat!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error PDF: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void importExcel() {
        try {
            javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
            int result = chooser.showOpenDialog(this);

            if (result == javax.swing.JFileChooser.APPROVE_OPTION) {
                java.io.File file = chooser.getSelectedFile();

                org.apache.poi.ss.usermodel.Workbook workbook = new org.apache.poi.xssf.usermodel.XSSFWorkbook(new java.io.FileInputStream(file));
                org.apache.poi.ss.usermodel.Sheet sheet = workbook.getSheetAt(0);

                repo.getSemua().clear();

                for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                    org.apache.poi.ss.usermodel.Row row = sheet.getRow(i);

                    String tanggalStr = row.getCell(0).getStringCellValue();
                    String desk = row.getCell(1).getStringCellValue();
                    String jenisStr = row.getCell(2).getStringCellValue();
                    double jumlah = row.getCell(3).getNumericCellValue();

                    LocalDate tanggal = LocalDate.parse(tanggalStr);

                    Transaksi t = new Transaksi(desk, jumlah, JenisTransaksi.valueOf(jenisStr), tanggal);
                    repo.tambah(t);
                }

                tableModel.fireTableDataChanged();
                updateRingkasan();
                workbook.close();
                JOptionPane.showMessageDialog(this, "Import berhasil!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error Import: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelHeader = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        panelInput = new javax.swing.JPanel();
        lblDeskripsi = new javax.swing.JLabel();
        lblJumlahUang = new javax.swing.JLabel();
        lblJenis = new javax.swing.JLabel();
        lblTanggal = new javax.swing.JLabel();
        txtDeskInput = new javax.swing.JTextField();
        txtJumlahUang = new javax.swing.JTextField();
        cbJenis = new javax.swing.JComboBox<>();
        dateMasuk = new com.toedter.calendar.JDateChooser();
        btnTambah = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        panelTable = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTransaksi = new javax.swing.JTable();
        panelBottom = new javax.swing.JPanel();
        panelRingkasan = new javax.swing.JPanel();
        lblTotalMasuk = new javax.swing.JLabel();
        lblTotalKeluar = new javax.swing.JLabel();
        lblTotalSaldo = new javax.swing.JLabel();
        panelExport = new javax.swing.JPanel();
        btnExportExc = new javax.swing.JButton();
        btnExportPDF = new javax.swing.JButton();
        btnImport = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new javax.swing.BoxLayout(getContentPane(), javax.swing.BoxLayout.Y_AXIS));

        panelHeader.setBackground(new java.awt.Color(255, 255, 255));
        panelHeader.setPreferredSize(new java.awt.Dimension(800, 60));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setText("APLIKASI KEUANGAN PRIBADI");
        panelHeader.add(jLabel1);

        getContentPane().add(panelHeader);

        panelInput.setBackground(new java.awt.Color(255, 255, 255));
        panelInput.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Input Keuangan", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 16))); // NOI18N
        panelInput.setPreferredSize(new java.awt.Dimension(800, 250));

        lblDeskripsi.setText("Deskripsi");

        lblJumlahUang.setText("Jumlah");

        lblJenis.setText("Jenis");

        lblTanggal.setText("Tanggal");

        cbJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnTambah.setText("Tambah");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnEdit.setText("Ubah");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelInputLayout = new javax.swing.GroupLayout(panelInput);
        panelInput.setLayout(panelInputLayout);
        panelInputLayout.setHorizontalGroup(
            panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelInputLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDeskripsi)
                    .addComponent(lblJumlahUang)
                    .addComponent(lblJenis)
                    .addComponent(lblTanggal))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 61, Short.MAX_VALUE)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelInputLayout.createSequentialGroup()
                        .addComponent(btnTambah)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txtDeskInput)
                        .addComponent(txtJumlahUang)
                        .addComponent(cbJenis, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(dateMasuk, javax.swing.GroupLayout.DEFAULT_SIZE, 633, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelInputLayout.setVerticalGroup(
            panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInputLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDeskripsi)
                    .addComponent(txtDeskInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblJumlahUang)
                    .addComponent(txtJumlahUang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblJenis)
                    .addComponent(cbJenis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTanggal)
                    .addComponent(dateMasuk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelInputLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah)
                    .addComponent(btnEdit)
                    .addComponent(btnHapus))
                .addContainerGap())
        );

        getContentPane().add(panelInput);

        panelTable.setBackground(new java.awt.Color(255, 255, 255));
        panelTable.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Daftar Keuangan", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 16))); // NOI18N
        panelTable.setPreferredSize(new java.awt.Dimension(800, 350));
        panelTable.setLayout(new java.awt.BorderLayout());

        tblTransaksi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblTransaksi.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                tblTransaksiAncestorAdded(evt);
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jScrollPane1.setViewportView(tblTransaksi);

        panelTable.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        getContentPane().add(panelTable);

        panelBottom.setBackground(new java.awt.Color(255, 255, 255));
        panelBottom.setPreferredSize(new java.awt.Dimension(800, 120));
        panelBottom.setLayout(new java.awt.BorderLayout());

        panelRingkasan.setBackground(new java.awt.Color(255, 255, 255));
        panelRingkasan.setPreferredSize(new java.awt.Dimension(200, 100));
        panelRingkasan.setLayout(new java.awt.GridLayout(3, 1, 5, 5));

        lblTotalMasuk.setText("Total Pemasukan  :");
        lblTotalMasuk.setPreferredSize(new java.awt.Dimension(20, 20));
        panelRingkasan.add(lblTotalMasuk);

        lblTotalKeluar.setText("Total Pengeluaran :");
        panelRingkasan.add(lblTotalKeluar);

        lblTotalSaldo.setText("Saldo   :");
        panelRingkasan.add(lblTotalSaldo);

        panelBottom.add(panelRingkasan, java.awt.BorderLayout.LINE_START);

        panelExport.setLayout(new java.awt.GridLayout(3, 1, 5, 5));

        btnExportExc.setText("Export Excel");
        btnExportExc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportExcActionPerformed(evt);
            }
        });
        panelExport.add(btnExportExc);

        btnExportPDF.setText("Export PDF");
        btnExportPDF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportPDFActionPerformed(evt);
            }
        });
        panelExport.add(btnExportPDF);

        btnImport.setText("import Data");
        btnImport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImportActionPerformed(evt);
            }
        });
        panelExport.add(btnImport);

        panelBottom.add(panelExport, java.awt.BorderLayout.LINE_END);

        getContentPane().add(panelBottom);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tblTransaksiAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_tblTransaksiAncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_tblTransaksiAncestorAdded

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        tambahTransaksi();
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        ubahTransaksi();
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        hapusTransaksi();
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnExportExcActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportExcActionPerformed
        exportExcel();
    }//GEN-LAST:event_btnExportExcActionPerformed

    private void btnExportPDFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportPDFActionPerformed
        exportPDF();
    }//GEN-LAST:event_btnExportPDFActionPerformed

    private void btnImportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImportActionPerformed
        importExcel();
    }//GEN-LAST:event_btnImportActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            // biarin default
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new KeuanganPribadiFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnExportExc;
    private javax.swing.JButton btnExportPDF;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnImport;
    private javax.swing.JButton btnTambah;
    private javax.swing.JComboBox<String> cbJenis;
    private com.toedter.calendar.JDateChooser dateMasuk;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDeskripsi;
    private javax.swing.JLabel lblJenis;
    private javax.swing.JLabel lblJumlahUang;
    private javax.swing.JLabel lblTanggal;
    private javax.swing.JLabel lblTotalKeluar;
    private javax.swing.JLabel lblTotalMasuk;
    private javax.swing.JLabel lblTotalSaldo;
    private javax.swing.JPanel panelBottom;
    private javax.swing.JPanel panelExport;
    private javax.swing.JPanel panelHeader;
    private javax.swing.JPanel panelInput;
    private javax.swing.JPanel panelRingkasan;
    private javax.swing.JPanel panelTable;
    private javax.swing.JTable tblTransaksi;
    private javax.swing.JTextField txtDeskInput;
    private javax.swing.JTextField txtJumlahUang;
    // End of variables declaration//GEN-END:variables
}
