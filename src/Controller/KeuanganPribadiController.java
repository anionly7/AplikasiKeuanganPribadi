package Controller;

import Model.Transaksi;
import Model.TransaksiDAO;
import java.sql.SQLException;
import java.util.List;

public class KeuanganPribadiController {
     //membuat objek DAO untuk mengakses database transaksi
    private final TransaksiDAO dao = new TransaksiDAO();

    //menambahkan transaksi baru ke dalam database
    public void tambahTransaksi(Transaksi t) throws SQLException {
        dao.insert(t);
    }

    //mengubah data transaksi yang sudah ada di database
    public void editTransaksi(Transaksi t) throws SQLException {
        dao.update(t);
    }

    //menghapus transaksi berdasarkan ID
    public void hapusTransaksi(int id) throws SQLException {
        dao.delete(id);
    }

    //mengambil semua data transaksi dari database
    public List<Transaksi> getSemuaTransaksi() throws SQLException {
        return dao.getAll();
    }

    //mencari transaksi berdasarkan jenis
    public List<Transaksi> cariTransaksiBerdasarkanJenis(String jenis) throws SQLException {
        return dao.getByJenis(jenis);
    }

    //mengecek apakah data transaksi yang diberikan sudah ada (duplikat)
    public boolean cekDuplikat(Transaksi t) throws SQLException {
        return dao.isDuplicate(t);
    }

    //menghitung total saldo berdasarkan semua transaksi
    public double hitungSaldo() throws SQLException {
        List<Transaksi> list = dao.getAll();
        double saldo = 0;
        for (Transaksi t : list) {
            if (t.getJenis().equals("Pemasukkan")) {
                saldo += t.getJumlah();   // tambahkan pemasukan
            } else {
                saldo -= t.getJumlah();   // kurangkan pengeluaran
            }
        }
        return saldo;
    }
}
