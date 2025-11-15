package Database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseKeuanganSetup {
    //membuat tabel untuk transaksi
    public static void main(String[] args) {
        String sqlTransaksi = "CREATE TABLE IF NOT EXISTS transaksi ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "tanggal DATE, "
                + "jenis VARCHAR(20), "
                + "kategori VARCHAR(50), "
                + "keterangan TEXT, "
                + "jumlah DOUBLE"
                + ");";

        try (Connection conn = DatabaseKeuanganConnection.getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute(sqlTransaksi);
            System.out.println( "Tabel 'transaksi' berhasil dibuat atau sudah ada.");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
