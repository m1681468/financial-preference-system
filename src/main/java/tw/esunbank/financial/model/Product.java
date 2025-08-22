package tw.esunbank.financial.model;

public class Product {
	private int productNo;
	private String productName;
	private Double price;
	private Double feeRate;
	
	public int getProductNo() {
		return productNo;
	}
	public void setProductNo(int productNo) {
		this.productNo = productNo;
	}
	
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	
	public Double getPrice() {
		return price;
	}
	
	public Double getFeeRate() {
		return feeRate;
	}
	
}
