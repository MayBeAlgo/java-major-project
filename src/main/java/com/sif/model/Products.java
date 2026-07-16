package sif.model;

public class Products
{
	private String productName;
	private String productId;
	private String totalPurchases;
	private String stockQuantity;
	private String category;
	private String sellingPrice;
	
	//getters
	public String getProductName()
	{
		return productName;
	}
	
	public String getProductId()
	{
		return productId;
	}
	
	public String getTotalPurchases()
	{
		return totalPurchases;
	}
	
	public String getStockQuantity()
	{
		return stockQuantity;
	}
	
	public String getCategory()
	{
		return category;
	}
	
	//setters
	public void setProductName(String productName)
	{
		this.productName = productName;
	}
	
	public void setProductId(String productId)
	{
		this.productId = productId;
	}
	
	public void setTotalPurchases(String totalPurchases)
	{
		this.totalPurchases = totalPurchases;
	}
	
	public void setStockQuantity(String stockQuantity)
	{
		this.stockQuantity = stockQuantity;
	}
	
	public void setCategory(String category)
	{
		this.category = category;
	}
}