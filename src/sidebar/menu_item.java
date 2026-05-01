package sidebar;

import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class menu_item extends javax.swing.JPanel {

   
    public ArrayList<menu_item> getSubmenu() {
        return submenu;
    }

    private ActionListener act;
    
    private final ArrayList<menu_item> submenu = new ArrayList<>();
  
    public menu_item(String menu_name, ActionListener act) {
        initComponents();
        
        nama_menu.setText(menu_name);
        
        
        
        if(act != null) {
            this.act = act;
        }
        this.setSize(new Dimension(Integer.MAX_VALUE, 45));
        this.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        this.setMinimumSize(new Dimension(Integer.MAX_VALUE, 45));
        
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        nama_menu = new javax.swing.JLabel();

        setBackground(new java.awt.Color(51, 65, 85));
        setPreferredSize(new java.awt.Dimension(200, 63));
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                formMousePressed(evt);
            }
        });

        nama_menu.setBackground(new java.awt.Color(255, 255, 255));
        nama_menu.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        nama_menu.setForeground(new java.awt.Color(255, 255, 255));
        nama_menu.setText("Menu");
        nama_menu.setFocusable(false);
        nama_menu.setMinimumSize(new java.awt.Dimension(31, 16));
        nama_menu.setPreferredSize(new java.awt.Dimension(31, 16));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(nama_menu, javax.swing.GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(nama_menu, javax.swing.GroupLayout.DEFAULT_SIZE, 51, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private boolean showing = false;
    private void formMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMousePressed
//        setBackground(new java.awt.Color(255,255,255));
        if(showing) {
            hidemenu();
        }else {
            showmenu();
        }
        if(act != null) {
            act.actionPerformed(null);
        }
    }//GEN-LAST:event_formMousePressed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel nama_menu;
    // End of variables declaration//GEN-END:variables

    private void hidemenu() {
        new Thread (new Runnable() {
            @Override
            public void run() {
                for (int i = submenu. size () - 1; i >= 0; i -- ) {
                    sleep();
                    submenu.get(i).setVisible(false);
                    submenu.get(i).hidemenu() ;
                }
                getParent().repaint () ;
                getParent().revalidate () ;
                showing = false;
            }
           }).start();
        }
    
    private void showmenu() {
        new Thread(new Runnable() {
            public void run () {
                for(int i = 0; i < submenu.size(); i++) {
                    sleep();
                    submenu.get(i).setVisible(true);
                }
                showing = true;
                getParent().repaint();
                getParent().revalidate();
            }
        }).start();
    }
    
    private void sleep() {
        try {
            Thread.sleep(20);
        } catch (Exception e) {
        }
    }
}
