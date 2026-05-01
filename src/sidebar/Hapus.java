package sidebar;

import javax.swing.JOptionPane;

public class Hapus extends javax.swing.JPanel {

    public Hapus() {
        initComponents();
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        btnupdate = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txtidbarang = new javax.swing.JTextField();

        jLabel2.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 18)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("MASUKAN ID BARANG");

        btnupdate.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        btnupdate.setText("Hapus");
        btnupdate.addActionListener(this::btnupdateActionPerformed);

        jLabel1.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 14)); // NOI18N
        jLabel1.setText("Id Barang         :");

        txtidbarang.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 14)); // NOI18N
        txtidbarang.addActionListener(this::txtidbarangActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnupdate)
                    .addComponent(txtidbarang, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(139, Short.MAX_VALUE))
            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel2)
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtidbarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addComponent(btnupdate)
                .addContainerGap(159, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnupdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnupdateActionPerformed
        String idBarang = txtidbarang.getText().trim().toUpperCase();

        if (idBarang.isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID Barang tidak boleh kosong!");
            return;
        }

        try (java.sql.Connection conn = ta_semester2.Koneksi.getConnection()) {

            boolean ditemukan;
            try (java.sql.PreparedStatement ps = conn.prepareStatement(
                    "SELECT id_barang FROM barang WHERE id_barang = ?")) {
                ps.setString(1, idBarang);
                try (java.sql.ResultSet rs = ps.executeQuery()) {
                    ditemukan = rs.next();
                }
            }

            if (!ditemukan) {
                JOptionPane.showMessageDialog(null, "Barang dengan ID " + idBarang + " tidak ditemukan.");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                null,
                "Yakin ingin menghapus barang dengan ID: " + idBarang + "?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) return;

            // Eksekusi hapus
            try (java.sql.PreparedStatement psHapus = conn.prepareStatement(
                    "DELETE FROM barang WHERE id_barang = ?")) {
                psHapus.setString(1, idBarang);
                int rows = psHapus.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(null, "Barang berhasil dihapus!");
                    txtidbarang.setText("");
                } else {
                    JOptionPane.showMessageDialog(null, "Gagal menghapus barang.");
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_btnupdateActionPerformed

    private void txtidbarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtidbarangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtidbarangActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnupdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField txtidbarang;
    // End of variables declaration//GEN-END:variables
}
