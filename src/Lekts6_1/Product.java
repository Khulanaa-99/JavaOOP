package Lekts6_1;

public class Product {

	private String name;
    private int price;
    private int quantity;
    
    public long setPrice (){
    	return price;
    	}
    
    public long setTotal (){
    	return price * quantity;
    	}
    
    public boolean isAvailable (){
    	return quantity > 0;
    	}
    
    public void setPrice(int price) {
        if (price > 0) {
            this.price = price;
        }
    }
    
    public void sell(int n) {
        if (n > 0 && quantity >= n) {
            quantity -= n;
            System.out.println(n + " shirheg zaragdlaa");
        } else {
            System.out.println("Vldegdel hvreltsehgui!");
        }
    }
    
    public Product(String name, int price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }


    public String getName() {
        return name;
    }


    public int getQuantity() {
        return quantity;
    }
}
 
