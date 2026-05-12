package sidebar;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class GrafikPenjualan extends javax.swing.JPanel {

    public GrafikPenjualan() {
        setOpaque(false);
        setLayout(new BorderLayout());
        loadGrafik();
    }

    private void loadGrafik() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        try (Connection conn = ta_semester2.Koneksi.getConnection()) {
//          Modul 3 - Fungsi Agregat
            String sql = "SELECT k.category, SUM(dt.jumlah) AS total_terjual " +
                "FROM detail_transaksi dt " +
                "JOIN barang b ON dt.id_barang = b.id_barang " +
                "JOIN kategori k ON b.id_kategori = k.id_kategori " +
                "JOIN transaksi t ON dt.id_transaksi = t.id_transaksi " +
                "WHERE t.tanggal >= DATE_SUB(CURDATE(), INTERVAL 7 DAY) " +
                "GROUP BY k.category " +
                "ORDER BY total_terjual DESC";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            boolean adaData = false;
            while (rs.next()) {
                dataset.addValue(
                    rs.getDouble("total_terjual"), 
                        "Total Stok Terjual",
                    rs.getString("category")
                );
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

        // Buat Bar Chart
        JFreeChart chart = ChartFactory.createBarChart(
            "Stok Terjual per Kategori (7 Hari Terakhir)", 
            "Kategori",                                  // label sumbu X
            "Jumlah Stok Terjual ",                      // label sumbu Y
            dataset,
            PlotOrientation.VERTICAL,                    // batang menjulang ke atas
            true,   // legend
            true,   // tooltips
            false   // urls
        );

        // Styling chart
        chart.setBackgroundPaint(new Color(30, 30, 30, 180));
        chart.getTitle().setPaint(Color.WHITE);
        chart.getTitle().setFont(new Font("Segoe UI", Font.BOLD, 16));
        chart.getLegend().setBackgroundPaint(new Color(30, 30, 30, 150));
        chart.getLegend().setItemPaint(Color.WHITE);

        // Styling plot
        CategoryPlot plot = chart.getCategoryPlot();
        plot.setBackgroundPaint(new Color(30, 30, 30, 100));
        plot.setOutlineVisible(false);
        plot.setRangeGridlinePaint(Color.GRAY);

        // Styling sumbu X
        CategoryAxis xAxis = plot.getDomainAxis();
        xAxis.setLabelPaint(Color.WHITE);
        xAxis.setTickLabelPaint(Color.WHITE);
        xAxis.setLabelFont(new Font("Segoe UI", Font.BOLD, 12));
        xAxis.setTickLabelFont(new Font("Segoe UI", Font.PLAIN, 11));

        // Styling sumbu Y
        NumberAxis yAxis = (NumberAxis) plot.getRangeAxis();
        yAxis.setLabelPaint(Color.WHITE);
        yAxis.setTickLabelPaint(Color.WHITE);
        yAxis.setLabelFont(new Font("Segoe UI", Font.BOLD, 12));
        yAxis.setTickLabelFont(new Font("Segoe UI", Font.PLAIN, 11));

        // Styling batang
        BarRenderer renderer = new BarRenderer() {
            private final Color[] colors = {
                new Color(52, 152, 219),   // biru
                new Color(46, 204, 113),   // hijau
                new Color(231, 76, 60),    // merah
                new Color(241, 196, 15),   // kuning
                new Color(155, 89, 182),   // ungu
                new Color(230, 126, 34),   // orange
                new Color(26, 188, 156),   // tosca
                new Color(236, 112, 99),   // salmon
            };

            @Override
            public java.awt.Paint getItemPaint(int row, int column) {
                return colors[column % colors.length];
            }
        };

        renderer.setDrawBarOutline(false);
        renderer.setShadowVisible(false);
        renderer.setMaximumBarWidth(0.1);

        plot.setRenderer(renderer);

        // Tambah ke panel
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setOpaque(false);
        chartPanel.setPreferredSize(new Dimension(600, 420));

        this.add(chartPanel, BorderLayout.CENTER);
        this.revalidate();
        this.repaint();
    }
}