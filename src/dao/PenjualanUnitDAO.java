/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Koneksi;
import model.PenjualanUnit;

/**
 *
 * @author kayla
 */
public class PenjualanUnitDAO {
    public ArrayList<PenjualanUnit> getAllPenjualan() {
    ArrayList<PenjualanUnit> list = new ArrayList<>();

    try {
        Connection conn = Koneksi.getKoneksi();
        String sql = "SELECT * FROM penjualan_unit";
        PreparedStatement pst = conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            PenjualanUnit p = new PenjualanUnit();
            p.setNoRangka(rs.getString("no_rangka"));
            p.setTipe(rs.getString("tipe"));
            p.setPembeli(rs.getString("pembeli"));
            p.setHarga(rs.getDouble("harga"));

            list.add(p);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
    public void simpan(PenjualanUnit p) {
    try {
        Connection conn = Koneksi.getKoneksi();
        String sql = "INSERT INTO penjualan_unit (no_rangka, tipe, pembeli, harga) VALUES (?, ?, ?, ?)";

        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, p.getNoRangka());
        pst.setString(2, p.getTipe());
        pst.setString(3, p.getPembeli());
        pst.setDouble(4, p.getHarga());

        pst.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    public void update(PenjualanUnit p) {
    try {
        Connection conn = Koneksi.getKoneksi();
        String sql = "UPDATE penjualan_unit SET tipe=?, pembeli=?, harga=? WHERE no_rangka=?";

        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, p.getTipe());
        pst.setString(2, p.getPembeli());
        pst.setDouble(3, p.getHarga());
        pst.setString(4, p.getNoRangka());

        pst.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    public void hapus(String noRangka) {
    try {
        Connection conn = Koneksi.getKoneksi();
        String sql = "DELETE FROM penjualan_unit WHERE no_rangka=?";

        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, noRangka);

        pst.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
}
