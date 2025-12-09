/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ghozali
 */
package Backend;

import java.sql.*;

public class DBHelper {
    private static Connection connection;
    private static ResultSet rs;
    private static Statement stmt;

    public static void openConnection() {
        if (connection == null) {
            try {
                String url = "jdbc:postgresql://localhost:5432/sistem_pengiriman";
                String user = "postgres";
                String password = "123";

                Class.forName("org.postgresql.Driver");
                connection = DriverManager.getConnection(url, user, password);

            } catch (Exception e) {
                System.out.println("Error koneksi: " + e.getMessage());
            }
        }
    }

    public static ResultSet selectQuery(String query) {
        openConnection();
        try {
            stmt = connection.createStatement();
            rs = stmt.executeQuery(query);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }

    public static int insertQueryGetId(String sql) {
        openConnection();
        int result = -1;
        try {
            Statement stmt = connection.createStatement();
            stmt.executeUpdate(sql, Statement.RETURN_GENERATED_KEYS);
            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                result = rs.getInt(1);
            }

            rs.close();
            stmt.close();
        } catch (Exception e) {
            e.printStackTrace();
            result = -1;
        }
        return result;
    }

    public static boolean executeQuery(String query) {
        openConnection();
        boolean result = false;

        try {
            Statement stmt = connection.createStatement();
            stmt.executeUpdate(query);
            result = true;
            stmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }
}
