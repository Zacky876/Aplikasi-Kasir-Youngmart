package sidebar;

import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import ta_semester2.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class form_admin extends javax.swing.JPanel {

    private String mode;
    private menu_utama menu;
    
    public form_admin(menu_utama menu, String mode) {
        this.menu = menu;
        initComponents();
        this.mode = mode;

        loadKategori();

        nama_halaman.setText(mode);

        if (mode.equalsIgnoreCase("Tambah Barang")) {
            generateId();
            tf_id.setEnabled(false);
        }
    }
    // Overloading 
    public form_admin(menu_utama menu, String mode, String idBarang) {
        this.menu = menu;
        initComponents();
        
        this.mode = mode;
        loadKategori();
        
        nama_halaman.setText(mode);
        loadData(idBarang);
        
        tf_id.setEnabled(false);
    }
    private void loadKategori() {
    try {
        Connection conn = Koneksi.getConnection();
        String sql = "SELECT category FROM kategori";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        tf_nama1.removeAllItems(); // hapus default

        while (rs.next()) {
            tf_nama1.addItem(rs.getString("category"));
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}
    
    private void loadData(String idBarang) {
        try {
            System.out.println("ID dicari: " + idBarang);
             
            Connection conn = Koneksi.getConnection();
            // Modul 5 4 - Join dan sub query
            String sql = "SELECT b.*, " +
             "(SELECT category FROM kategori k WHERE k.id_kategori = b.id_kategori) AS category " +
             "FROM barang b WHERE b.id_barang=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, idBarang);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                tf_id.setText(rs.getString("id_barang"));
                tf_nama.setText(rs.getString("nama_barang"));
                txtHarga.setText(rs.getString("harga"));
                txtStok.setText(rs.getString("stok"));
                tf_nama1.setSelectedItem(rs.getString("category"));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    private void generateId() {
    try {
        Connection conn = Koneksi.getConnection();
        String sql = "SELECT id_barang FROM barang ORDER BY id_barang DESC LIMIT 1";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            String id = rs.getString("id_barang"); 
            int angka = Integer.parseInt(id.substring(3)); 
            angka++;

            String newId = String.format("BRG%03d", angka);
            tf_id.setText(newId);

        } else {
            tf_id.setText("BRG001");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}
    
    private void clearForm() {
        tf_id.setText("");
        tf_nama.setText("");
        txtHarga.setText("");
        txtStok.setText("");
        tf_nama1.setSelectedIndex(0);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel6 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        nama_halaman = new javax.swing.JLabel();
        tf_nama1 = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        tf_id = new javax.swing.JTextField();
        tf_nama = new javax.swing.JTextField();
        txtHarga = new javax.swing.JTextField();
        txtStok = new javax.swing.JTextField();

        setBackground(new java.awt.Color(255, 255, 255));
        setMaximumSize(new java.awt.Dimension(2147483647, 2147483647));

        jLabel6.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 18)); // NOI18N
        jLabel6.setText("Jenis Barang                        :");

        jButton1.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jButton1.setText("Simpan");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        nama_halaman.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 24)); // NOI18N
        nama_halaman.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        nama_halaman.setText("Halaman admin");
        nama_halaman.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        tf_nama1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel2.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 18)); // NOI18N
        jLabel2.setText("Kode Barang                        :");

        jLabel3.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 18)); // NOI18N
        jLabel3.setText("Nama Barang                      :");

        jLabel4.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 18)); // NOI18N
        jLabel4.setText("Jumlah Stok                         :");

        jLabel5.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 18)); // NOI18N
        jLabel5.setText("Harga                                   :");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(nama_halaman, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(tf_nama)
                                    .addComponent(tf_id)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtStok, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tf_nama1, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButton1))))
                        .addGap(0, 182, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(nama_halaman)
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(tf_id, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(tf_nama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(tf_nama1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addComponent(jButton1)
                .addContainerGap(160, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        
        if (tf_nama.getText().isEmpty() ||
            txtHarga.getText().isEmpty() ||
            txtStok.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Semua field wajib diisi!");
            return;
        }
        
        try {
            Connection conn = Koneksi.getConnection();
            String id = tf_id.getText();
            String nama = tf_nama.getText();
            int harga = Integer.parseInt(txtHarga.getText());
            int stok = Integer.parseInt(txtStok.getText());
            String kategori = tf_nama1.getSelectedItem().toString();
            int idKategori = 0;

            String sqlKategori = "SELECT id_kategori FROM kategori WHERE category=?";
            PreparedStatement psKategori = conn.prepareStatement(sqlKategori);
            psKategori.setString(1, kategori);
            ResultSet rsKategori = psKategori.executeQuery();

            if (rsKategori.next()) {
                idKategori = rsKategori.getInt("id_kategori");
            } else {
                JOptionPane.showMessageDialog(null, "Kategori tidak ditemukan!");
                return;
            }

            // FUNGSI TAMBAH
            if (mode.equalsIgnoreCase("Tambah Barang")) {

                // Cek duplikat ID hanya saat tambah
                String cek = "SELECT * FROM barang WHERE id_barang=?";
                PreparedStatement psCek = conn.prepareStatement(cek);
                psCek.setString(1, id);
                ResultSet rsCek = psCek.executeQuery();

                if (rsCek.next()) {
                    JOptionPane.showMessageDialog(null, "ID sudah digunakan!");
                    return;
                }

                String sql = "INSERT INTO barang (id_barang, id_kategori, nama_barang, harga, stok) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, id);
                ps.setInt(2, idKategori);
                ps.setString(3, nama);
                ps.setInt(4, harga);
                ps.setInt(5, stok);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan!");
                menu.showForm(new DataBarang(menu));
                clearForm();
                generateId();
            }

            // FUNGSI UPDATE
            else if (mode.equalsIgnoreCase("Update Barang")) {

                String sql = "UPDATE barang SET id_kategori=?, nama_barang=?, harga=?, stok=? WHERE id_barang=?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, idKategori);
                ps.setString(2, nama);
                ps.setInt(3, harga);
                ps.setInt(4, stok);
                ps.setString(5, id);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(null, "Data berhasil diupdate!");
                menu.showForm(new DataBarang(menu));
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Harga/Stok harus angka!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_jButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel nama_halaman;
    private javax.swing.JTextField tf_id;
    private javax.swing.JTextField tf_nama;
    private javax.swing.JComboBox<String> tf_nama1;
    private javax.swing.JTextField txtHarga;
    private javax.swing.JTextField txtStok;
    // End of variables declaration//GEN-END:variables
}
