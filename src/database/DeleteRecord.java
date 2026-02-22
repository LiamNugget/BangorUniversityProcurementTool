package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteRecord {

	public static boolean deletePurchase(int purchaseId) throws SQLException {
		String sql = "DELETE FROM procurement_data WHERE id = ?";

		try (Connection connection = DatabaseConnector.connect();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			statement.setInt(1, purchaseId);
			int affectedRows = statement.executeUpdate();
			return affectedRows > 0;
		}
	}
}
