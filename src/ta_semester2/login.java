package ta_semester2;

//import ta_semester2.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class login extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(login.class.getName());
    
    Connection conn = Koneksi.getConnection();
 
    public login() {
        initComponents();  
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        usernametxt = new javax.swing.JTextField();
        btnLogin = new javax.swing.JButton();
        pwtxt = new javax.swing.JPasswordField();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel1.setText("Username: ");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(170, 80, 70, 16);

        jLabel2.setText("Password:");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(170, 130, 72, 16);

        usernametxt.addActionListener(this::usernametxtActionPerformed);
        getContentPane().add(usernametxt);
        usernametxt.setBounds(120, 100, 150, 26);

        btnLogin.setText("Login");
        btnLogin.addActionListener(this::btnLoginActionPerformed);
        getContentPane().add(btnLogin);
        btnLogin.setBounds(160, 190, 76, 27);

        pwtxt.addActionListener(this::pwtxtActionPerformed);
        getContentPane().add(pwtxt);
        pwtxt.setBounds(120, 160, 150, 26);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icon/bg_login.png"))); // NOI18N
        getContentPane().add(jLabel3);
        jLabel3.setBounds(0, 0, 400, 320);

        setSize(new java.awt.Dimension(414, 328));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void usernametxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usernametxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_usernametxtActionPerformed

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
// Modul 7 Exception Handling
        try {
            String sql = "SELECT * FROM user WHERE username=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, usernametxt.getText());
            ps.setString(2, new String(pwtxt.getPassword()));

            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                String role = rs.getString("role");
                String id_user = rs.getString("id_user");
                String username = usernametxt.getText();

                user user;

    //========== Modul 3 INHERITANCE atau Pewarisan Dari Admin dan user untuk perpindahan halaman ==========
                if (role.equalsIgnoreCase("admin")) {
                    user = new admin(username, role, id_user);
                } else {
                    user = new kasir(username, role, id_user);
                }

                user.aksesMenu(); //abstract

                JOptionPane.showMessageDialog(null, "Login berhasil sebagai " + user.getRole());

                new sidebar.menu_utama(user.getRole(), user.getIdUser(), user.username).setVisible(true);
                this.dispose();

            } else {
                JOptionPane.showMessageDialog(null, "Username atau Password salah!");
            }
        } catch (SQLException ex) {
            System.getLogger(login.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnLoginActionPerformed

    private void pwtxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pwtxtActionPerformed

    }//GEN-LAST:event_pwtxtActionPerformed

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new login().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPasswordField pwtxt;
    private javax.swing.JTextField usernametxt;
    // End of variables declaration//GEN-END:variables
}
