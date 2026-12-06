package akun;

import java.sql.Connection;
import java.sql.PreparedStatement;
import koneksi.KoneksiDB;

public class BuatAkunDarurat {
    public static void main(String[] args) {
        try {
            // Data akun baru yang akan dibuat
            String userBaru = "adminbaru";
            String passBaru = "12345";
            String namaLengkap = "Admin Darurat";
            String peran = "admin"; // Wajib "admin" atau "petugas"
            int aktif = 1;          // Wajib 1 agar akun aktif

            // Mengacak password menggunakan aturan PasswordUtil
            String passHash = PasswordUtil.buatHash(passBaru.toCharArray());

            // Menyimpan ke tabel pengguna di database
            String sql = "INSERT INTO pengguna (username, nama_lengkap, peran, aktif, password_hash) VALUES (?, ?, ?, ?, ?)";
            
            try (Connection con = KoneksiDB.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                
                ps.setString(1, userBaru);
                ps.setString(2, namaLengkap);
                ps.setString(3, peran);
                ps.setInt(4, aktif);
                ps.setString(5, passHash);

                ps.executeUpdate();
                System.out.println("BERHASIL! Silakan login dengan:");
                System.out.println("Username: " + userBaru);
                System.out.println("Password: " + passBaru);
            }
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
            e.printStackTrace();
        }
    }
}