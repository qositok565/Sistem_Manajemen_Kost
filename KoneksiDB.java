/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemmanajemenkost;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class KoneksiDB {
    private static Connection koneksi;
    
    public static Connection getKoneksi() {
        if (koneksi == null) {
            try {
                // --- KONFIGURASI POSTGRESQL ANDA ---
                String url = "jdbc:postgresql://localhost:5432/DB_Sistem_Manajemen_Kost"; // GANTI NAMA DATABASE
                String user = "postgres"; // GANTI USERNAME POSTGRE
                String password = "qositok565"; // GANTI PASSWORD POSTGRE
                // ------------------------------------
               
                Class.forName("org.postgresql.Driver");
                koneksi = DriverManager.getConnection(url, user, password);

            } catch (ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null, "Driver PostgreSQL tidak ditemukan. Pastikan JAR sudah ditambahkan: " + e.getMessage(), "Koneksi Error", JOptionPane.ERROR_MESSAGE);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Gagal terhubung ke database. Cek user/password atau status PostgreSQL: " + e.getMessage(), "Koneksi Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        return koneksi;
    }
}
