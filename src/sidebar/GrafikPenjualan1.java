package sidebar;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class GrafikPenjualan1 extends javax.swing.JPanel {

    public GrafikPenjualan1() {
        setOpaque(false);
        setLayout(new BorderLayout());
        loadGrafik();
    }

    private void loadGrafik() {
        DefaultPieDataset dataset = new DefaultPieDataset();

        try (Connection conn = ta_semester2.Koneksi.getConnection()) {

            String sql = "SELECT k.category, SUM(dt.subtotal) AS total_penjualan " +
                         "FROM detail_transaksi dt " +
                         "JOIN barang b ON dt.id_barang = b.id_barang " +
                         "JOIN kategori k ON b.id_kategori = k.id_kategori " +
                         "JOIN transaksi t ON dt.id_transaksi = t.id_transaksi " +
                         "WHERE t.tanggal >= DATE_SUB(CURDATE(), INTERVAL 7 DAY) " +
                         "GROUP BY k.category " +
                         "ORDER BY total_penjualan DESC";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            boolean adaData = false;
            while (rs.next()) {
                dataset.setValue(rs.getString("category"), rs.getDouble("total_penjualan"));
                adaData = true;
            }

            if (!adaData) {
                JOptionPane.showMessageDialog(this, "Tidak ada data penjualan dalam 7 hari terakhir.");
                return;
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            return;
        }

        // Buat Pie Chart
        JFreeChart chart = ChartFactory.createPieChart(
            "Penjualan per Kategori (7 Hari Terakhir)",
            dataset,
            true,   // legend
            true,   // tooltips
            false
        );

        // Styling
        chart.setBackgroundPaint(new Color(30, 30, 30, 180));
        chart.getTitle().setPaint(Color.WHITE);
        chart.getTitle().setFont(new Font("Segoe UI", Font.BOLD, 16));
        chart.getLegend().setBackgroundPaint(new Color(30, 30, 30, 150));
        chart.getLegend().setItemPaint(Color.WHITE);

        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setBackgroundPaint(new Color(30, 30, 30, 100));
        plot.setOutlineVisible(false);
        plot.setLabelFont(new Font("Segoe UI", Font.PLAIN, 12));
        plot.setLabelBackgroundPaint(new Color(255, 255, 255, 180));
        plot.setLabelOutlinePaint(null);
        plot.setLabelShadowPaint(null);

        // Tambah ke panel
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setOpaque(false);
        chartPanel.setPreferredSize(new Dimension(600, 420));

        this.add(chartPanel, BorderLayout.CENTER);
        this.revalidate();
        this.repaint();
    }
}