package sidebar;

import ta_semester2.Koneksi;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.CallableStatement;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JFrame;

public class kasir extends javax.swing.JPanel {

    private String idUser;
    private String lastIdTransaksi;
    
    public kasir(String idUser, String namauser) {
        initComponents();
        setOpaque(false);         
        setTanggalHariIni();
        
        nm_barang.removeAllItems();
        nm_barang.addItem("-- Pilih Barang --");
        loadBarang();
         
        this.idUser = idUser;
        nm_kasir.setText(namauser); 
        
        
 
        jTable1.setModel(new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID Barang", "Nama", "Harga", "Jumlah", "Subtotal"}
        )); 
        
        nm_barang.addItem("-- Pilih Barang --");
        total_bayar.setText("");
        nominal.setText("Rp. 0");
        bayartxt.setText("");
        kembaliantxt.setText("");
    }
     
    private void setTanggalHariIni() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String today = sdf.format(new Date());
        TanggalTXT.setText(today);
    }
    
    private void hitungTotal() {
        int total = 0;

        for (int i = 0; i < jTable1.getRowCount(); i++) {
            String subtotalStr = jTable1.getValueAt(i, 4).toString().replaceAll("[^0-9]", "");
            total += Integer.parseInt(subtotalStr);
        }

        total_bayar.setText(String.valueOf(total));
        nominal.setText("Rp. " + total);
    }
    
    private void hitungKembalian() {
        try {
            if (total_bayar.getText().isEmpty() || bayartxt.getText().isEmpty()) {
                kembaliantxt.setText("Rp. 0");
                return;
            }

            int total = Integer.parseInt(total_bayar.getText().replaceAll("[^0-9]", ""));
            int bayarUang = Integer.parseInt(bayartxt.getText().replaceAll("[^0-9]", ""));
            int kembali = bayarUang - total;

            kembaliantxt.setText("Rp. " + kembali);

            if (kembali < 0) {
                kembaliantxt.setForeground(java.awt.Color.RED);
            } else {
                kembaliantxt.setForeground(java.awt.Color.BLACK);
            }

        } catch (NumberFormatException e) {
            kembaliantxt.setText("Rp. 0");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        nm_kasir = new javax.swing.JTextField();
        nm_customer = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        TanggalTXT = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        kd_barang = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        harga = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jumlah_barang = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btn_tambah = new javax.swing.JButton();
        btn_hapus = new javax.swing.JButton();
        btn_simpan = new javax.swing.JButton();
        nominal = new javax.swing.JTextField();
        total_bayar = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        bayartxt = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        kembaliantxt = new javax.swing.JTextField();
        nm_barang = new javax.swing.JComboBox<>();

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Halaman Kasir");

        jLabel3.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        jLabel3.setText("Nama Kasir");

        jLabel4.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        jLabel4.setText("Nama Customer");

        nm_kasir.setEditable(false);
        nm_kasir.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N

        nm_customer.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        jLabel5.setText("Tanggal");

        TanggalTXT.setEditable(false);
        TanggalTXT.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N

        jLabel6.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        jLabel6.setText("Kode Barang");

        kd_barang.setEditable(false);
        kd_barang.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        jLabel7.setText("Nama Barang");

        jLabel8.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        jLabel8.setText("Harga");

        harga.setEditable(false);
        harga.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        jLabel9.setText("Jumlah");

        jumlah_barang.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        btn_tambah.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        btn_tambah.setText("Tambah");
        btn_tambah.addActionListener(this::btn_tambahActionPerformed);

        btn_hapus.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        btn_hapus.setText("Hapus");
        btn_hapus.addActionListener(this::btn_hapusActionPerformed);

        btn_simpan.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        btn_simpan.setText("Simpan");
        btn_simpan.addActionListener(this::btn_simpanActionPerformed);

        nominal.setBackground(new java.awt.Color(0, 204, 255));
        nominal.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 24)); // NOI18N
        nominal.setText("Rp. 0");

        total_bayar.setEditable(false);
        total_bayar.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        total_bayar.setEnabled(false);

        jLabel10.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        jLabel10.setText("Total Bayar");

        jLabel11.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        jLabel11.setText("Bayar");

        bayartxt.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        bayartxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                bayartxtKeyReleased(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        jLabel12.setText("Kembalian");

        kembaliantxt.setEditable(false);
        kembaliantxt.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        kembaliantxt.setEnabled(false);

        nm_barang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        nm_barang.addActionListener(this::nm_barangActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4))
                        .addGap(61, 61, 61)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(nm_kasir)
                            .addComponent(nm_customer, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE))
                        .addGap(187, 187, 187)
                        .addComponent(jLabel5)
                        .addGap(18, 18, 18)
                        .addComponent(TanggalTXT, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel6)
                                        .addComponent(kd_barang, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(18, 18, 18)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel7)
                                        .addComponent(nm_barang, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(18, 18, 18)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(harga, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel8))
                                    .addGap(18, 18, 18)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jumlah_barang, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel9))
                                    .addGap(0, 0, Short.MAX_VALUE))
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(3, 3, 3)
                                .addComponent(btn_simpan, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(nominal, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(140, 140, 140)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addComponent(jLabel12))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(kembaliantxt, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(bayartxt, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(total_bayar, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(36, 36, 36)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btn_tambah)
                            .addComponent(btn_hapus))
                        .addGap(109, 109, 109))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel5)
                        .addComponent(TanggalTXT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(nm_kasir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(nm_customer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(69, 69, 69)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(kd_barang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(harga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jumlah_barang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nm_barang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btn_tambah, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btn_hapus, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10)
                            .addComponent(total_bayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(bayartxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel12)
                            .addComponent(kembaliantxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(btn_simpan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(nominal, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE)))
                .addGap(0, 79, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btn_tambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tambahActionPerformed
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        
        if (nm_barang.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(null, "Pilih barang dulu!");
            return;
        }
        
        String idBarang = kd_barang.getText();
        String nama = nm_barang.getSelectedItem().toString();
        int hrg = Integer.parseInt(harga.getText().isEmpty() ? "0" : harga.getText());
        int jumlah = Integer.parseInt(jumlah_barang.getText().isEmpty() ? "0" : jumlah_barang.getText());

        int subtotal = hrg * jumlah;

        model.addRow(new Object[]{idBarang, nama, "Rp. " + hrg, jumlah, "Rp. " + subtotal});

        hitungTotal();
        
        
    }//GEN-LAST:event_btn_tambahActionPerformed

    private void btn_hapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_hapusActionPerformed
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        int selectedRow = jTable1.getSelectedRow();

        if (selectedRow != -1) {
            model.removeRow(selectedRow);
            hitungTotal();
        } else {
            JOptionPane.showMessageDialog(null, "Pilih data yang mau dihapus!");
        }
    }//GEN-LAST:event_btn_hapusActionPerformed

    private void btn_simpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_simpanActionPerformed
        if (jTable1.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "Belum ada barang!");
            return;
        }

        if (bayartxt.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Masukkan uang bayar!");
            return;
        }
        
        if (!bayartxt.getText().matches("[0-9]+")) {
            JOptionPane.showMessageDialog(null, 
                "Uang bayar tidak valid! Hanya angka yang diperbolehkan.", 
                "Input Tidak Valid", 
                JOptionPane.ERROR_MESSAGE);
            bayartxt.requestFocus();
            return;
        }

        int kembali = Integer.parseInt(kembaliantxt.getText().replaceAll("[^0-9-]", ""));
        if (kembali < 0) {
            JOptionPane.showMessageDialog(null, 
                "Uang bayar kurang! Kekurangan: Rp. " + Math.abs(kembali), 
                "Pembayaran Tidak Valid", 
                JOptionPane.ERROR_MESSAGE);
            bayartxt.requestFocus();
            return;
        }

        btn_simpan.setEnabled(false);

        String idUser = this.idUser;
        String tanggal = TanggalTXT.getText();

        int total = Integer.parseInt(total_bayar.getText().replaceAll("[^0-9]", ""));

        new javax.swing.SwingWorker<Void, Void>() {

            @Override
            protected Void doInBackground() throws Exception {
                Connection conn = null;

                try {
                    // Modul 9 - Database Transaction 
                    conn = Koneksi.getConnection();
                    conn.setAutoCommit(false);
                    
                    // Modul6 - Stored Procedur
                    CallableStatement cs = conn.prepareCall("{call simpan_transaksi(?,?,?,?)}");
                    cs.setString(1, idUser);
                    cs.setString(2, tanggal);
                    cs.setInt(3, total);
                    cs.registerOutParameter(4, java.sql.Types.INTEGER);
                    cs.execute();

                    lastIdTransaksi = String.valueOf(cs.getInt(4));

                    String sqlDetail = "INSERT INTO detail_transaksi (id_transaksi, id_barang, jumlah, subtotal) VALUES (?, ?, ?, ?)";
                    PreparedStatement pstDetail = conn.prepareStatement(sqlDetail);

                    for (int i = 0; i < jTable1.getRowCount(); i++) {
                        String idBarang = jTable1.getValueAt(i, 0).toString();
                        int jumlah = Integer.parseInt(jTable1.getValueAt(i, 3).toString());

                        int subtotal = Integer.parseInt(jTable1.getValueAt(i, 4).toString().replaceAll("[^0-9]", ""));

                        pstDetail.setString(1, lastIdTransaksi);
                        pstDetail.setString(2, idBarang);
                        pstDetail.setInt(3, jumlah);
                        pstDetail.setInt(4, subtotal);
                        pstDetail.addBatch();
                    }

                    pstDetail.executeBatch();
                    // Disini untuk penutup Database Transaction
                    conn.commit();
                    cs.close();
                    pstDetail.close();
                    
                    // ada rollback jika eror
                } catch (Exception e) {
                    if (conn != null) conn.rollback();
                    throw e;
                }

                return null;
            }

            @Override
            protected void done() {
                btn_simpan.setEnabled(true);

                try {
                    get();
                    JOptionPane.showMessageDialog(null, "Transaksi berhasil disimpan!");

                    tampilkan_struck();

                    ((DefaultTableModel) jTable1.getModel()).setRowCount(0);
                    hitungTotal();
                    bayartxt.setText("");
                    kembaliantxt.setText("Rp. 0");
                    kembaliantxt.setForeground(java.awt.Color.BLACK);

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
                }
            }

        }.execute();
    }//GEN-LAST:event_btn_simpanActionPerformed

    private void bayartxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_bayartxtKeyReleased

        String input = bayartxt.getText();

        if (!input.isEmpty()) {
            if (!input.matches("[0-9]+")) {
                bayartxt.setBackground(new java.awt.Color(255, 153, 153));
                kembaliantxt.setText("Rp. 0");
                JOptionPane.showMessageDialog(null, 
                    "Input tidak valid! Hanya angka yang diperbolehkan.", 
                    "Peringatan", 
                    JOptionPane.WARNING_MESSAGE);
                // Hapus karakter non-angka otomatis
                bayartxt.setText(input.replaceAll("[^0-9]", ""));
                bayartxt.setBackground(java.awt.Color.WHITE);
                hitungKembalian();
            } else {
                bayartxt.setBackground(java.awt.Color.WHITE);
                hitungKembalian();
            }
        } else {
            bayartxt.setBackground(java.awt.Color.WHITE);
            kembaliantxt.setText("Rp. 0");
        }
    }//GEN-LAST:event_bayartxtKeyReleased

    private void nm_barangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nm_barangActionPerformed
        if (nm_barang.getSelectedItem() == null) return;

        String selected = nm_barang.getSelectedItem().toString();

        if (selected.equals("-- Pilih Barang --")) {
            kd_barang.setText("");
            harga.setText("");
            return;
        }

        try {
            Connection conn = Koneksi.getConnection();
            String sql = "SELECT * FROM barang WHERE nama_barang=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, selected);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                kd_barang.setText(rs.getString("id_barang"));
                harga.setText(rs.getString("harga"));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }//GEN-LAST:event_nm_barangActionPerformed

    private void tampilkan_struck() {
        try {
            String idtransaksi = lastIdTransaksi; // langsung pakai ini
            String bayar = bayartxt.getText();
            String kembalian = kembaliantxt.getText();

            JFrame frame = new JFrame("Struk");
            frame.setContentPane(new struk(idtransaksi, bayar, kembalian));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    private void loadBarang() {
        try {
            Connection conn = Koneksi.getConnection();
            String sql = "SELECT id_barang, nama_barang, harga FROM barang";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            nm_barang.removeAllItems();

            while (rs.next()) {
                nm_barang.addItem(rs.getString("nama_barang"));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField TanggalTXT;
    private javax.swing.JTextField bayartxt;
    private javax.swing.JButton btn_hapus;
    private javax.swing.JButton btn_simpan;
    private javax.swing.JButton btn_tambah;
    private javax.swing.JTextField harga;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jumlah_barang;
    private javax.swing.JTextField kd_barang;
    private javax.swing.JTextField kembaliantxt;
    private javax.swing.JComboBox<String> nm_barang;
    private javax.swing.JTextField nm_customer;
    private javax.swing.JTextField nm_kasir;
    private javax.swing.JTextField nominal;
    private javax.swing.JTextField total_bayar;
    // End of variables declaration//GEN-END:variables
}
