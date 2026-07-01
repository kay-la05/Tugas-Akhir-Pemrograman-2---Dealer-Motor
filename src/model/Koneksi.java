package model;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class Koneksi {

    private static Connection koneksi;

    public static Connection getKoneksi() {

        if (koneksi == null) {

            try {

                String url =
                        "jdbc:mysql://localhost:3306/db_DealerMotor_231011402802";

                String user = "root";
                String password = "";

                Class.forName("com.mysql.cj.jdbc.Driver");

                koneksi =
                        DriverManager.getConnection(
                                url,
                                user,
                                password);

                System.out.println("Koneksi Berhasil");

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Koneksi Gagal : "
                        + e.getMessage());

            }
        }

        return koneksi;
    }
}
