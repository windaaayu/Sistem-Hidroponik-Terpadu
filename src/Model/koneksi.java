package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class koneksi {
    private static Connection mysqlconfig;
    public static Connection configDB() throws SQLException {
        try {
            String url = "jdbc:mysql://localhost:3306/logindb";
            String username = "root";
            String password = "";

            mysqlconfig = DriverManager.getConnection(url, username, password);
            System.out.println("Koneksi Berhasil");
        } catch (SQLException e) {
            System.out.println("Koneksi gagal! " + e.getMessage());
        }

        return mysqlconfig;
    }

    public static Connection getConnection() {
          try {
        return configDB();
    } catch (SQLException e) {
        System.out.println("Gagal mendapatkan koneksi: " + e.getMessage());
        return null;
    }
    }
}