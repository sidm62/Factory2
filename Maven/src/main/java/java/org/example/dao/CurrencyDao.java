package java.org.example.dao;

import org.example.datasource.MariaDbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CurrencyDao {

    public double getExchangeRate(String abbreviation) throws SQLException {

        String sql = "SELECT exchange_rate FROM currency WHERE abbreviation = ?";

        try (Connection conn = MariaDbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, abbreviation);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("exchange_rate");
                } else {
                    throw new SQLException("Currency not found: " + abbreviation);
                }
            }
        }
    }
}