/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import model.Koneksi;
import model.Motor;

public class MotorDAO {

    public void simpan(Motor motor) {

        try {
            Connection conn = Koneksi.getKoneksi();

            String sql = "INSERT INTO motor(kode_motor,nama_motor,warna,harga,stok) VALUES(?,?,?,?,?)";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, motor.getKodeMotor());
            pst.setString(2, motor.getNamaMotor());
            pst.setString(3, motor.getWarna());
            pst.setDouble(4, motor.getHarga());
            pst.setInt(5, motor.getStok());

            pst.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public ArrayList<Motor> getAllMotor() {
    ArrayList<Motor> list = new ArrayList<>();

    try {
        Connection conn = Koneksi.getKoneksi();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM motor");

        while (rs.next()) {
            Motor motor = new Motor();

            motor.setKodeMotor(rs.getString("kode_motor"));
            motor.setNamaMotor(rs.getString("nama_motor"));
            motor.setWarna(rs.getString("warna"));
            motor.setHarga(rs.getDouble("harga"));
            motor.setStok(rs.getInt("stok"));

            list.add(motor);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
    public java.util.ArrayList<Motor> cariMotor(String keyword) {
    java.util.ArrayList<Motor> list = new java.util.ArrayList<>();

    try {
        Connection conn = Koneksi.getKoneksi();
        String sql = "SELECT * FROM motor WHERE nama_motor LIKE ?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, "%" + keyword + "%");
        java.sql.ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            Motor motor = new Motor();
            motor.setKodeMotor(rs.getString("kode_motor"));
            motor.setNamaMotor(rs.getString("nama_motor"));
            motor.setWarna(rs.getString("warna"));
            motor.setHarga(rs.getDouble("harga"));
            motor.setStok(rs.getInt("stok"));

            list.add(motor);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
    public void update(Motor motor) {
    try {
        Connection conn = Koneksi.getKoneksi();

        String sql = "UPDATE motor SET nama_motor=?, warna=?, harga=?, stok=? WHERE kode_motor=?";

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, motor.getNamaMotor());
        pst.setString(2, motor.getWarna());
        pst.setDouble(3, motor.getHarga());
        pst.setInt(4, motor.getStok());
        pst.setString(5, motor.getKodeMotor());

        pst.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
    
}
    public void hapus(String kodeMotor) {
    try {
        Connection conn = Koneksi.getKoneksi();

        String sql = "DELETE FROM motor WHERE kode_motor=?";

        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, kodeMotor);

        pst.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}