package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.Purchase;

public class UpdateRecord {

	public static boolean updatePurchase(int purchaseId, Purchase updated) throws SQLException {
		String sql = "UPDATE procurement_data SET unit_name = ?, unit_quantity = ?, unit_price = ? WHERE id = ?";

		try (Connection connection = DatabaseConnector.connect();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			statement.setString(1, updated.getUnitName());
			statement.setInt(2, updated.getUnitQuantity());
			statement.setDouble(3, updated.getUnitPrice());
			statement.setInt(4, purchaseId);
			int affectedRows = statement.executeUpdate();
			return affectedRows > 0;
		}
	}
}
