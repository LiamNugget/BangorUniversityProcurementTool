package model;

public class Purchase {

	private int id;
	private String unitName;
	private int unitQuantity;
	private double unitPrice;

	public Purchase(int id, String unitName, int unitQuantity, double unitPrice) {
		this.id = id;
		this.unitName = unitName;
		this.unitQuantity = unitQuantity;
		this.unitPrice = unitPrice;
	}

	public Purchase(String unitName, int unitQuantity, double unitPrice) {
		this(0, unitName, unitQuantity, unitPrice);
	}

	public int getId() {
		return id;
	}

	public String getUnitName() {
		return unitName;
	}

	public int getUnitQuantity() {
		return unitQuantity;
	}

	public double getUnitPrice() {
		return unitPrice;
	}

	@Override
	public String toString() {
		return "ID: " + id + ", Unit Name: " + unitName + ", Quantity: " + unitQuantity + ", Price: " + unitPrice;
	}
}
