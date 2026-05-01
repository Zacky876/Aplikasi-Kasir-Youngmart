package sidebar;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class PanelImage extends JPanel {
    Image gambar;
    
    public PanelImage() {
        gambar = new ImageIcon(getClass().getResource("/icon/new kasir.jpeg")).getImage();
    }
    
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(gambar, 0, 0, getWidth(), getHeight(), this);
    }
}
