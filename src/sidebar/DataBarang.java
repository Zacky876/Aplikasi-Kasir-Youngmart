package sidebar;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.FlowLayout;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;

public class DataBarang extends javax.swing.JPanel {

    private menu_utama menu;
    
    public DataBarang(menu_utama menu) {
        this.menu = menu;
        initComponents();
        setTable();
        
        databarang.setBackground(new Color(255, 255, 255, 80)); // transparan putih
        databarang.setForeground(Color.BLACK);
        
        databarang.setOpaque(false);
        ((javax.swing.table.DefaultTableCellRenderer) databarang.getDefaultRenderer(Object.class))
                .setOpaque(false);

        // Bikin scrollpane transparan
        jScrollPane1.setOpaque(false);
        jScrollPane1.getViewport().setOpaque(false);

        // Optional: hilangkan background header biar lebih clean
        databarang.getTableHeader().setOpaque(false);
        databarang.getTableHeader().setBackground(new Color(0,0,0,0));

        loadData();
        
        jButton1.addActionListener(e -> searchData());
    
        jTextField2.addActionListener(e -> searchData());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField1 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        databarang = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();

        jTextField1.setText("jTextField1");

        databarang.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(databarang);

        jLabel1.setText("SEARCH: ");

        jTextField2.addActionListener(this::jTextField2ActionPerformed);

        jButton1.setText("Cari");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1)
                .addContainerGap(121, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 249, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable databarang;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables

    private void setTable() {
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5; 
            }
        };

        model.addColumn("ID Barang");
        model.addColumn("Nama Barang");
        model.addColumn("Kategori");
        model.addColumn("Harga");
        model.addColumn("Stok");
        model.addColumn("Aksi"); // kolom baru untuk tombol

        databarang.setModel(model);

        // Set tinggi baris agar tombol muat
        databarang.setRowHeight(35);

        // Set renderer dan editor untuk kolom Aksi (index 5)
        databarang.getColumn("Aksi").setCellRenderer(new AksiButtonRenderer());
        databarang.getColumn("Aksi").setCellEditor(new AksiButtonEditor(new JCheckBox(), this));
        databarang.getColumn("Aksi").setPreferredWidth(160);
    }
    
    private void loadData() {
        DefaultTableModel model = (DefaultTableModel) databarang.getModel();
        model.setRowCount(0);

        try (java.sql.Connection conn = ta_semester2.Koneksi.getConnection()) {

            String sql = "SELECT b.id_barang, b.nama_barang, k.category, b.harga, b.stok " +
                         "FROM barang b " +
                         "LEFT JOIN kategori k ON b.id_kategori = k.id_kategori " +
                         "ORDER BY b.id_barang ASC";

            try (java.sql.PreparedStatement ps = conn.prepareStatement(sql);
                 java.sql.ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getString("id_barang"),
                        rs.getString("nama_barang"),
                        rs.getString("category"),
                        "Rp. " + rs.getInt("harga"),
                        rs.getInt("stok"),
                        "AKSI" // nilai dummy untuk kolom aksi
                    });
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    // search Data
    private void searchData() {
        String keyword = jTextField2.getText().trim().toLowerCase();

        DefaultTableModel model = (DefaultTableModel) databarang.getModel();
        model.setRowCount(0);

        try (java.sql.Connection conn = ta_semester2.Koneksi.getConnection()) {

            String sql = "SELECT b.id_barang, b.nama_barang, k.category, b.harga, b.stok " +
                         "FROM barang b " +
                         "LEFT JOIN kategori k ON b.id_kategori = k.id_kategori " +
                         "WHERE LOWER(b.id_barang)   LIKE ? " +
                         "   OR LOWER(b.nama_barang) LIKE ? " +
                         "   OR LOWER(k.category)    LIKE ? " +
                         "   OR CAST(b.harga AS CHAR) LIKE ? " +
                         "   OR CAST(b.stok  AS CHAR) LIKE ? " +
                         "ORDER BY b.id_barang ASC";

            try (java.sql.PreparedStatement ps = conn.prepareStatement(sql)) {
                String param = "%" + keyword + "%";
                for (int i = 1; i <= 5; i++) ps.setString(i, param);

                try (java.sql.ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        model.addRow(new Object[]{
                            rs.getString("id_barang"),
                            rs.getString("nama_barang"),
                            rs.getString("category"),
                            "Rp. " + rs.getInt("harga"),
                            rs.getInt("stok"),
                            "AKSI"
                        });
                    }
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }

        if (jTextField2.getText().trim().isEmpty()) {
            loadData();
        }
    }
    
    public void editBarang(String idBarang) {
        menu.showForm(new form_admin(menu, "Update Barang", idBarang));
    }

    // Dipanggil saat tombol Hapus diklik
    public void hapusBarang(String idBarang) {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus barang dengan ID: " + idBarang + "?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        try (java.sql.Connection conn = ta_semester2.Koneksi.getConnection();
             java.sql.PreparedStatement ps = conn.prepareStatement(
                     "DELETE FROM barang WHERE id_barang = ?")) {

            ps.setString(1, idBarang);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Barang berhasil dihapus!");
                loadData(); // refresh tabel
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus barang.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // Renderer tampilan dua tombol di setiap baris kolom Aksi
    class AksiButtonRenderer extends JPanel implements TableCellRenderer {
        private JButton btnEdit = new JButton("Edit");
        private JButton btnHapus = new JButton("Hapus");

        public AksiButtonRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 5, 3));

            setOpaque(false);

            btnEdit.setBackground(new Color(52, 152, 219, 150)); // semi transparan
            btnEdit.setForeground(Color.WHITE);
            btnEdit.setFocusPainted(false);
            btnEdit.setOpaque(true);

            btnHapus.setBackground(new Color(231, 76, 60, 150)); // semi transparan
            btnHapus.setForeground(Color.WHITE);
            btnHapus.setFocusPainted(false);
            btnHapus.setOpaque(true);

            add(btnEdit);
            add(btnHapus);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            return this;
        }
    }
    
    class AksiButtonEditor extends DefaultCellEditor {
        private JPanel panel = new JPanel();
        private JButton btnEdit = new JButton("Edit");
        private JButton btnHapus = new JButton("Hapus");
        private DataBarang parentPanel;
        private String idBarang;

        public AksiButtonEditor(JCheckBox checkBox, DataBarang parentPanel) {
            super(checkBox);
            this.parentPanel = parentPanel;

            panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 3));

            panel.setOpaque(false);

            btnEdit.setBackground(new Color(52, 152, 219, 150));
            btnEdit.setForeground(Color.WHITE);
            btnEdit.setFocusPainted(false);

            btnHapus.setBackground(new Color(231, 76, 60, 150));
            btnHapus.setForeground(Color.WHITE);
            btnHapus.setFocusPainted(false);

            btnEdit.addActionListener(e -> {
                fireEditingStopped();
                parentPanel.editBarang(idBarang);
            });

            btnHapus.addActionListener(e -> {
                fireEditingStopped();
                parentPanel.hapusBarang(idBarang);
            });

            panel.add(btnEdit);
            panel.add(btnHapus);
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            // Ambil ID Barang dari kolom 0 di baris yang diklik
            idBarang = table.getValueAt(row, 0).toString();
            return panel;
        }

        @Override
        public Object getCellEditorValue() {
            return "AKSI";
        }
    }

}
