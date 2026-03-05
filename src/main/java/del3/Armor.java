package del3;

public class Armor extends Item{
	//Instance variables
	private int armorRating;

	//Constructors
	public Armor(String name, String type, int price, int armorRating){
		super(name, type, price);
		this.armorRating = armorRating;
	}

	public Armor(String name, String type, int armorRating){
		super(name, type, 0);
		this.armorRating = armorRating;
	}

	//Getter/setter
	public int getArmorRating() {
		return armorRating;
	}

	public void setArmorRating(int armorRating) {
		this.armorRating = armorRating;
	}
}

