package koneksidatabase;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class FormLogin implements ActionListener {
    
    JFrame frame;
    JTextField txtUserID;
    JPasswordField txtPassword;
    JLabel lblUserID, lblPassword;
    JButton btnLogin, btnReset;

    public FormLogin() {
    	
        frame = new JFrame("Form Login");
        frame.setSize(350, 250);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); 
        frame.setLocationRelativeTo(null); 

        lblUserID = new JLabel("userID:");
        lblUserID.setBounds(50, 50, 80, 25);
        frame.add(lblUserID);

        txtUserID = new JTextField();
        txtUserID.setBounds(130, 50, 150, 25);
        frame.add(txtUserID);

        lblPassword = new JLabel("password:");
        lblPassword.setBounds(50, 90, 80, 25);
        frame.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(130, 90, 150, 25);
        frame.add(txtPassword);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(130, 130, 70, 25);
        btnLogin.addActionListener(this); 
        btnLogin.setFocusable(false);
        frame.add(btnLogin);

        btnReset = new JButton("Reset");
        btnReset.setBounds(210, 130, 70, 25);
        btnReset.addActionListener(this);
        btnReset.setFocusable(false);
        frame.add(btnReset);
        
        frame.setVisible(true);
    }

    public static void main(String[] args) { new FormLogin(); }
    
    @Override
    public void actionPerformed(ActionEvent event) {
        if (event.getSource() == btnLogin) {
            prosesLogin();
        }
        
        if (event.getSource() == btnReset) {
            kosongkanForm();
        }
    }

    private void prosesLogin() {
        String username = txtUserID.getText();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Silakan isi userID dan password!", 
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (Connection conn = Koneksi.getConnection()) {
        	if (conn == null) {
                JOptionPane.showMessageDialog(frame, "Validasi gagal! Database tidak terhubung.", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                System.out.println("Program dihentikan.");
                System.exit(0);
                return;
            }

            String sql = "SELECT * FROM user WHERE username = ? AND password = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(frame, "Login Berhasil! Selamat datang, " + username);
            } else {
                JOptionPane.showMessageDialog(frame, "Username atau Password salah!", 
                        "Login Gagal", JOptionPane.ERROR_MESSAGE);
            }

            rs.close();
            pst.close();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(frame, "Terjadi kesalahan database: " + ex.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void kosongkanForm() {
        txtUserID.setText("");
        txtPassword.setText("");
    }
}