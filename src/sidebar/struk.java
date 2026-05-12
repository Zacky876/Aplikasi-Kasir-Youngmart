package sidebar;

import ta_semester2.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;


public class struk extends javax.swing.JPanel {

    private String idtransaksi;
    private String bayar;
    private String kembalian;
    
    public struk(String idtransaksi, String bayar, String kembalian) {
        initComponents();
        
        this.idtransaksi = idtransaksi;
        this.bayar = bayar;
        this.kembalian = kembalian;

        javax.swing.SwingUtilities.invokeLater(() -> {
            loaddata();
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        id_transaksi = new javax.swing.JLabel();
        nama_kasir = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        tanggal = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        subtotaltxt = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        total_hargatxt = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        uang_bayartxt = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        kembaliantxt = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        list_barang = new javax.swing.JPanel();

        setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/Desain tanpa judul (3).png"))); // NOI18N

        jLabel2.setText("No transaksi  :  ");

        jLabel3.setText("Kasir              :");

        id_transaksi.setText("jLabel4");

        nama_kasir.setText("jLabel5");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("youngmart");

        tanggal.setText("Tanggal");

        jLabel8.setText("-----------------------------------------------------------------------------");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel9.setText("Nama Menu");

        jLabel10.setText("-----------------------------------------------------------------------------");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setText("Harga");

        jLabel15.setText("----------------------------------------------------------------------------");

        jLabel16.setText("SubTotal      :");
        jLabel16.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel16.setNextFocusableComponent(list_barang);

        subtotaltxt.setText("Harga Subtotal");
        subtotaltxt.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        subtotaltxt.setNextFocusableComponent(list_barang);

        jLabel18.setText("Total            :");
        jLabel18.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel18.setNextFocusableComponent(list_barang);

        total_hargatxt.setText("Total Harga");
        total_hargatxt.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        total_hargatxt.setNextFocusableComponent(list_barang);

        jLabel20.setText("Bayar           :");
        jLabel20.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel20.setNextFocusableComponent(list_barang);

        uang_bayartxt.setText("uangbayar");
        uang_bayartxt.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        uang_bayartxt.setNextFocusableComponent(list_barang);

        jLabel22.setText("Kembalian  :");
        jLabel22.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel22.setNextFocusableComponent(list_barang);

        kembaliantxt.setText("uangkembalian");
        kembaliantxt.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        kembaliantxt.setNextFocusableComponent(list_barang);

        jLabel24.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel24.setText("TERIMAKASIH TELAH  ");

        jLabel25.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel25.setText("BERBELANJA DI YOUNGMART");

        list_barang.setBackground(new java.awt.Color(255, 255, 255));
        list_barang.setLayout(new javax.swing.BoxLayout(list_barang, javax.swing.BoxLayout.Y_AXIS));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(139, 139, 139)
                .addComponent(jLabel1))
            .addGroup(layout.createSequentialGroup()
                .addGap(139, 139, 139)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jLabel2)
                .addGap(6, 6, 6)
                .addComponent(id_transaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(57, 57, 57)
                .addComponent(tanggal))
            .addGroup(layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(nama_kasir, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jLabel8))
            .addGroup(layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jLabel9)
                .addGap(186, 186, 186)
                .addComponent(jLabel11))
            .addGroup(layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jLabel10))
            .addGroup(layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(list_barang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jLabel15))
            .addGroup(layout.createSequentialGroup()
                .addGap(190, 190, 190)
                .addComponent(jLabel16)
                .addGap(1, 1, 1)
                .addComponent(subtotaltxt))
            .addGroup(layout.createSequentialGroup()
                .addGap(190, 190, 190)
                .addComponent(jLabel18)
                .addGap(2, 2, 2)
                .addComponent(total_hargatxt))
            .addGroup(layout.createSequentialGroup()
                .addGap(190, 190, 190)
                .addComponent(jLabel20)
                .addGap(3, 3, 3)
                .addComponent(uang_bayartxt))
            .addGroup(layout.createSequentialGroup()
                .addGap(190, 190, 190)
                .addComponent(jLabel22)
                .addGap(4, 4, 4)
                .addComponent(kembaliantxt))
            .addGroup(layout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addComponent(jLabel24))
            .addGroup(layout.createSequentialGroup()
                .addGap(70, 70, 70)
                .addComponent(jLabel25))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jLabel1)
                .addGap(6, 6, 6)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(id_transaksi)
                    .addComponent(tanggal))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(nama_kasir))
                .addGap(12, 12, 12)
                .addComponent(jLabel8)
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(jLabel9))
                    .addComponent(jLabel11))
                .addGap(1, 1, 1)
                .addComponent(jLabel10)
                .addGap(7, 7, 7)
                .addComponent(list_barang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel16)
                    .addComponent(subtotaltxt))
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel18)
                    .addComponent(total_hargatxt))
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel20)
                    .addComponent(uang_bayartxt))
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel22)
                    .addComponent(kembaliantxt))
                .addGap(34, 34, 34)
                .addComponent(jLabel24)
                .addGap(5, 5, 5)
                .addComponent(jLabel25))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void loaddata() {
    try {
        Connection conn = Koneksi.getConnection();
        
//      Modul 8 – VIEW dan relasi join 
        String sql = "SELECT * FROM v_struk WHERE id_transaksi = ?";
        
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, idtransaksi);
        ResultSet rs = ps.executeQuery();
        
        System.out.println("ID Transaksi: " + idtransaksi);
        
        list_barang.removeAll();
        int lebarPanel = 320;

        int total = 0;
        int subtotalAll = 0;
        String tgl = "";
        String kasir = "";

        boolean adaData = false;
        
        while (rs.next()) {
            adaData = true;
            
            if (!adaData) {
                System.out.println("DATA KOSONG DARI VIEW!");
            }
            
            id_transaksi.setText(rs.getString("id_transaksi"));
            tgl    = rs.getString("tanggal");
            kasir  = rs.getString("nama_kasir");
            total  = rs.getInt("total_harga");

            String namaBarang = rs.getString("nama_barang");
            int harga         = rs.getInt("harga");
            int jumlah        = rs.getInt("jumlah");
            int subtotal      = rs.getInt("subtotal");  
            subtotalAll += subtotal;

            javax.swing.JPanel baris1 = new javax.swing.JPanel(new java.awt.GridLayout(1, 2));
            baris1.setBackground(java.awt.Color.WHITE);
            baris1.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
            baris1.setPreferredSize(new java.awt.Dimension(lebarPanel, 20));
            baris1.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 20));

            javax.swing.JLabel lblNama = new javax.swing.JLabel(namaBarang);
            lblNama.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));

            baris1.add(lblNama);
            baris1.add(new javax.swing.JLabel("")); 
            list_barang.add(baris1);
            
            javax.swing.JPanel baris2 = new javax.swing.JPanel(new java.awt.GridLayout(1, 2));
            baris2.setBackground(java.awt.Color.WHITE);
            baris2.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
            baris2.setPreferredSize(new java.awt.Dimension(lebarPanel, 20));
            baris2.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 20));

            javax.swing.JLabel lblQty = new javax.swing.JLabel("  " + jumlah + " X " + String.format("%,d", harga).replace(',', '.'));
            lblQty.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 11));

            javax.swing.JLabel lblSubtotal = new javax.swing.JLabel(
                "Rp " + String.format("%,d", subtotal).replace(',', '.'),
                javax.swing.SwingConstants.RIGHT  
            );
            lblSubtotal.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 11));

            baris2.add(lblQty);
            baris2.add(lblSubtotal);
            list_barang.add(baris2);

            list_barang.add(javax.swing.Box.createVerticalStrut(4));
        }
        
        list_barang.revalidate();
        list_barang.repaint();

        // ambil tinggi otomatis dari isi
        java.awt.Dimension size = list_barang.getPreferredSize();

        // pakai hasilnya
        list_barang.setPreferredSize(size);
        list_barang.setMaximumSize(new java.awt.Dimension(320, Integer.MAX_VALUE));

        
        tanggal.setText(tgl);
        nama_kasir.setText(kasir);
        total_hargatxt.setText("Rp. " + total);
        subtotaltxt.setText("Rp. " + subtotalAll);

        list_barang.revalidate();
        list_barang.repaint();

        uang_bayartxt.setText("Rp. " + bayar);
        kembaliantxt.setText("Rp. " + kembalian);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel id_transaksi;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel kembaliantxt;
    private javax.swing.JPanel list_barang;
    private javax.swing.JLabel nama_kasir;
    private javax.swing.JLabel subtotaltxt;
    private javax.swing.JLabel tanggal;
    private javax.swing.JLabel total_hargatxt;
    private javax.swing.JLabel uang_bayartxt;
    // End of variables declaration//GEN-END:variables
}
