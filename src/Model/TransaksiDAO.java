package Model;

import Database.DatabaseKeuanganConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransaksiDAO {

    //menambahkan data transaksi baru
    public void insert(Transaksi t) throws SQLException {
        String sql = "INSERT INTO transaksi (tanggal, jenis, kategori, keterangan, jumlah) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseKeuanganConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, new java.sql.Date(t.getTanggal().getTime()));
            ps.setString(2, t.getJenis());
            ps.setString(3, t.getKategori());
            ps.setString(4, t.getKeterangan());
            ps.setDouble(5, t.getJumlah());
            ps.executeUpdate();
        }
    }

    //mengubah data transaksi
    public void update(Transaksi t) throws SQLException {
        String sql = "UPDATE transaksi SET tanggal=?, jenis=?, kategori=?, keterangan=?, jumlah=? WHERE id=?";
        try (Connection conn = DatabaseKeuanganConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, new java.sql.Date(t.getTanggal().getTime()));
            ps.setString(2, t.getJenis());
            ps.setString(3, t.getKategori());
            ps.setString(4, t.getKeterangan());
            ps.setDouble(5, t.getJumlah());
            ps.setInt(6, t.getId());
            ps.executeUpdate();
        }
    }

    //menghapus data transaksi berdasarkan ID
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM transaksi WHERE id=?";
        try (Connection conn = DatabaseKeuanganConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    //mengambil semua data transaksi
    public List<Transaksi> getAll() throws SQLException {
        List<Transaksi> list = new ArrayList<>();
        String sql = "SELECT * FROM transaksi";
        try (Connection conn = DatabaseKeuanganConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Transaksi t = new Transaksi(
                        rs.getInt("id"),
                        rs.getDate("tanggal"),
                        rs.getString("jenis"),
                        rs.getString("kategori"),
                        rs.getString("keterangan"),
                        rs.getDouble("jumlah")
                );
                list.add(t);
            }
        }
        return list;
    }

    //mencari transaksi berdasarkan jenis ("Pemasukan" atau "Pengeluaran")
    public List<Transaksi> getByJenis(String jenis) throws SQLException {
        List<Transaksi> list = new ArrayList<>();
        String sql = "SELECT * FROM transaksi WHERE jenis = ? ORDER BY tanggal DESC";

        try (Connection conn = DatabaseKeuanganConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, jenis); // Menetapkan parameter jenis
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Transaksi t = new Transaksi(
                        rs.getInt("id"),
                        rs.getDate("tanggal"),
                        rs.getString("jenis"),
                        rs.getString("kategori"),
                        rs.getString("keterangan"),
                        rs.getDouble("jumlah")
                );
                list.add(t);
            }
        }
        return list;
    }

    //untuk mengecek apakah data transaksi yang akan disimpan, sudah ada di dalam database (duplikasi)
    public boolean isDuplicate(Transaksi t) throws SQLException {
        String sql = "SELECT COUNT(*) FROM transaksi WHERE tanggal=? AND jenis=? AND kategori=? AND keterangan=? AND jumlah=?";
        try (Connection conn = DatabaseKeuanganConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, new java.sql.Date(t.getTanggal().getTime()));
            ps.setString(2, t.getJenis());
            ps.setString(3, t.getKategori());
            ps.setString(4, t.getKeterangan());
            ps.setDouble(5, t.getJumlah());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0; // true jika sudah ada
            }
        }
        return false;
    }

}
