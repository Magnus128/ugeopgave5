package del3;

public class Item {
	//Instance variables
	private String name;
	private String type;
	private int price;

	//Constructors
	public Item(String name, String type, int price){
		this.name = name;
		this.type = type;
		this.price = price;
	}

	//Getters/setters
	public String getName() {
		return name;
	}
	public String getType() {
		return type;
	}
	public int getPrice() {
		return price;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setType(String type) {
		this.type = type;
	}
	public void setPrice(int price) {
		this.price = price;
	}

	//Methods
	public String toString(){
		return "Name: " + name + ", Type: " + type + ", Price: " + price;
	}
}
