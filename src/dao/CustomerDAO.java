/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import model.Customer;
import model.Koneksi;

public class CustomerDAO {

    public void simpan(Customer customer) {
        try {
            Connection conn = Koneksi.getKoneksi();
            String sql = "INSERT INTO customer(id_customer,nama_customer,alamat,telepon) VALUES(?,?,?,?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, customer.getIdCustomer());
            pst.setString(2, customer.getNamaCustomer());
            pst.setString(3, customer.getAlamat());
            pst.setString(4, customer.getTelepon());
            pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public ArrayList<Customer> getAllCustomer() {
    ArrayList<Customer> list = new ArrayList<>();

    try {
        Connection conn = Koneksi.getKoneksi();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM customer");

        while (rs.next()) {
            Customer customer = new Customer();

            customer.setIdCustomer(rs.getString("id_customer"));
            customer.setNamaCustomer(rs.getString("nama_customer"));
            customer.setAlamat(rs.getString("alamat"));
            customer.setTelepon(rs.getString("telepon"));

            list.add(customer);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

    public void update(Customer customer) {
    try {
        Connection conn = Koneksi.getKoneksi();

        String sql = "UPDATE customer SET nama_customer=?, alamat=?, telepon=? WHERE id_customer=?";

        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, customer.getNamaCustomer());
        pst.setString(2, customer.getAlamat());
        pst.setString(3, customer.getTelepon());
        pst.setString(4, customer.getIdCustomer());

        pst.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    public void hapus(String idCustomer) {
    try {
        Connection conn = Koneksi.getKoneksi();

        String sql = "DELETE FROM customer WHERE id_customer=?";

        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, idCustomer);

        pst.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    public ArrayList<Customer> cariCustomer(String keyword) {
    ArrayList<Customer> list = new ArrayList<>();

    try {
        Connection conn = Koneksi.getKoneksi();

        String sql = "SELECT * FROM customer WHERE nama_customer LIKE ?";

        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, "%" + keyword + "%");

        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            Customer customer = new Customer();

            customer.setIdCustomer(rs.getString("id_customer"));
            customer.setNamaCustomer(rs.getString("nama_customer"));
            customer.setAlamat(rs.getString("alamat"));
            customer.setTelepon(rs.getString("telepon"));

            list.add(customer);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
}