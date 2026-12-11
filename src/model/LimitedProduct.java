package model;

public class LimitedProduct extends Product {
	private int quantity;

	public LimitedProduct(String name, int price, int quantity) {
		super(name, price);
		this.quantity = quantity;
	}

	public void display() {
		System.out.println("製品名　：" + getName());
		System.out.println("価格　　：" + getPrice() + "円");
		System.out.println("限定数量：" + quantity + "個");
	}
}
