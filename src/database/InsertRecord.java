package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.Purchase;

public class InsertRecord {

	public static void insertPurchase(Purchase purchase) throws SQLException {
		String sql = "INSERT INTO procurement_data (unit_name, unit_quantity, unit_price) VALUES (?, ?, ?)";

		try (Connection connection = DatabaseConnector.connect();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			statement.setString(1, purchase.getUnitName());
			statement.setInt(2, purchase.getUnitQuantity());
			statement.setDouble(3, purchase.getUnitPrice());
			statement.executeUpdate();
		}
	}
}
