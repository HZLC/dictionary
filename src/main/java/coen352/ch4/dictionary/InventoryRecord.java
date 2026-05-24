package coen352.ch4.dictionary;

public class InventoryRecord implements Comparable<InventoryRecord>, ADTInventoryRecord {
	private String sku;
	private String name;
	private String description;
	private double unitPrice;
	private long qty;
	private double inventoryValue;
	private int reorderLevel;
	private int reorderTimeDays;
	private int reorderQty;
	private String discontinued;

	public InventoryRecord(String sku, String name, String description,
	                       double unitPrice, long qty, double inventoryValue,
	                       int reorderLevel, int reorderTimeDays,
	                       int reorderQty, String discontinued) {
		this.sku = sku;
		this.name = name;
		this.description = description;
		this.unitPrice = unitPrice;
		this.qty = qty;
		this.inventoryValue = inventoryValue;
		this.reorderLevel = reorderLevel;
		this.reorderTimeDays = reorderTimeDays;
		this.reorderQty = reorderQty;
		this.discontinued = discontinued;
	}

	public String getSku() {
		return sku;
	}

	public String getName() {
		return name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String des) {
		this.description = des;
	}

	public double getUnitPrice() {
		return unitPrice;
	}

	public long getQty() {
		return qty;
	}

	public double getInventoryValue() {
		return inventoryValue;
	}

	public int getReorderLevel() {
		return reorderLevel;
	}

	public int getReorderTimeDays() {
		return reorderTimeDays;
	}

	public int getReorderQty() {
		return reorderQty;
	}

	public String getDiscontinued() {
		return discontinued;
	}

	public int compareTo(InventoryRecord other) {
		return this.sku.compareTo(other.sku);
	}

	public String toString() {
		return "[" + sku + " | " + name + " | " + description +
				" | price=" + unitPrice + " | qty=" + qty +
				" | value=" + inventoryValue + "]";
	}
}