package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Purchase;

public class ViewRecords {

	public static List<Purchase> getAllPurchases() throws SQLException {
		List<Purchase> purchases = new ArrayList<>();
		String sql = "SELECT id, unit_name, unit_quantity, unit_price FROM procurement_data";

		try (Connection connection = DatabaseConnector.connect();
				PreparedStatement statement = connection.prepareStatement(sql);
				ResultSet resultSet = statement.executeQuery()) {

			while (resultSet.next()) {
				purchases.add(new Purchase(
						resultSet.getInt("id"),
						resultSet.getString("unit_name"),
						resultSet.getInt("unit_quantity"),
						resultSet.getDouble("unit_price")));
			}
		}

		return purchases;
	}
}
