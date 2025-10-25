/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemmanajemenkost;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;

public class Register extends JFrame implements ActionListener {
    
    // Deklarasi Komponen GUI
    private JTextField txtNamaLengkap, txtEmail;
    private JPasswordField pfKataSandi;
    private JCheckBox cbSetuju;
    private JButton btnDaftar;
    private JLabel lblJudul, lblKetentuan, lblMasuk;
    
    public Register() {
        // Pengaturan Dasar Jendela
        setTitle("Daftar ke SinKosTan");
        setSize(550, 450); // Ukuran disesuaikan
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Posisikan di tengah layar
        
        // Menggunakan GridBagLayout untuk penataan yang fleksibel
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10); // Padding antar komponen
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // --- 1. INISIALISASI KOMPONEN ---
        
        lblJudul = new JLabel("Daftar ke SinKosTan", SwingConstants.LEFT);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 24));
        
        txtNamaLengkap = new JTextField(20);
        txtEmail = new JTextField(20);
        pfKataSandi = new JPasswordField(20);
        
        lblKetentuan = new JLabel("<html>Dengan klik tombol daftar, saya telah membaca dan menyetujui serta tunduk kepada <font color='blue'>Ketentuan Layanan SinKosTan</font></html>");
        cbSetuju = new JCheckBox();
        
        btnDaftar = new JButton("SETUJU & BERGABUNG");
        btnDaftar.setBackground(Color.LIGHT_GRAY);
        btnDaftar.setOpaque(true);
        btnDaftar.setBorderPainted(false);
        
        lblMasuk = new JLabel("Sudah memiliki akun di SinKosTan? <html><font color='blue'><u>Masuk</u></font></html>", SwingConstants.CENTER);
        
        // Menambahkan ActionListener ke tombol
        btnDaftar.addActionListener(this);
        
        // --- 2. PENEMPATAN KOMPONEN MENGGUNAKAN GridBagLayout ---

        // Judul
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2; // Membentang 2 kolom
        add(lblJudul, gbc);
        
        // Nama Lengkap
        gbc.gridy++;
        gbc.gridwidth = 2; 
        add(new JLabel("Nama Lengkap"), gbc);
        gbc.gridy++;
        add(txtNamaLengkap, gbc);
        
        // Alamat Email
        gbc.gridy++;
        add(new JLabel("Alamat Email"), gbc);
        gbc.gridy++;
        add(txtEmail, gbc);
        
        // Kata Sandi
        gbc.gridy++;
        add(new JLabel("Kata Sandi"), gbc);
        gbc.gridy++;
        add(pfKataSandi, gbc);
        
        // Checkbox dan Ketentuan
        gbc.gridy++;
        gbc.gridwidth = 1; // Kembali ke 1 kolom
        gbc.anchor = GridBagConstraints.WEST;
        add(cbSetuju, gbc);
        
        gbc.gridx = 1;
        add(lblKetentuan, gbc);
        
        // Tombol Daftar
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(btnDaftar, gbc);
        
        // Tombol Pilihan lain (diabaikan tata letaknya agar cepat, asumsikan ada)
        gbc.gridy++;
        add(new JButton("Daftar dengan Google"), gbc);
        gbc.gridy++;
        add(new JButton("Daftar dengan Apple"), gbc);
        gbc.gridy++;
        add(new JButton("Daftar dengan Facebook"), gbc);

        // Link Masuk
        gbc.gridy++;
        gbc.anchor = GridBagConstraints.CENTER;
        add(lblMasuk, gbc);
        
        setVisible(true); // Tampilkan Jendela
    }

    // --- LOGIKA PENDAFTARAN (ACTION LISTENER) ---
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnDaftar) {
            String namaLengkap = txtNamaLengkap.getText();
            String email = txtEmail.getText();
            String kataSandi = String.valueOf(pfKataSandi.getPassword());
            
            // 1. Validasi Input
            if (namaLengkap.isEmpty() || email.isEmpty() || kataSandi.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (!cbSetuju.isSelected()) {
                JOptionPane.showMessageDialog(this, "Anda harus menyetujui Ketentuan Layanan!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // 2. Query Insert ke PostgreSQL
            String sql = "INSERT INTO pengguna (nama_lengkap, email, kata_sandi) VALUES (?, ?, ?)";
            Connection conn = KoneksiDB.getKoneksi();
            
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, namaLengkap);
                pst.setString(2, email);
                pst.setString(3, kataSandi);
                
                pst.executeUpdate();
                
                JOptionPane.showMessageDialog(this, "Pendaftaran Berhasil! Selamat datang di SinKosTan.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                bersihkanForm();
                
            } catch (SQLException ex) {
                if (ex.getSQLState().equals("23505")) { 
                    JOptionPane.showMessageDialog(this, "Email sudah terdaftar. Silakan gunakan email lain.", "Error Database", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Gagal mendaftar: " + ex.getMessage(), "Error Database", JOptionPane.ERROR_MESSAGE);
                }
            } finally {
                Arrays.fill(pfKataSandi.getPassword(), ' '); 
            }
        }
    }
    
    // Metode untuk mengosongkan form
    private void bersihkanForm() {
        txtNamaLengkap.setText("");
        txtEmail.setText("");
        pfKataSandi.setText("");
        cbSetuju.setSelected(false);
    }

    // Metode main untuk menjalankan aplikasi
    public static void main(String args[]) {
        // Menjalankan GUI pada Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            new Register();
        });
    }
}