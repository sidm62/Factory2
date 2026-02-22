package org.example;

import java.sql.*;

public class CurrencyApp {
    public static void main(String[] args) {
        String url = "jdbc:mariadb://localhost:3306/currencydb";
        String user = "root";
        String password = "YourPassword";

        String sql = "SELECT * FROM currency";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String abbr = rs.getString("abbreviation");
                String name = rs.getString("name");
                double rate = rs.getDouble("rate_to_usd");

                System.out.println(abbr + " - " + name + " = " + rate);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}