package del3;

public class Weapon extends Item {
	//Instance variables
	private int weaponPower;

	//Constructors
	public Weapon(String name, String type, int price, int weaponPower){
		super(name, type, price);
		this.weaponPower = weaponPower;
	}

	public Weapon(String name, String type, int weaponPower){
		super(name, type, 0);
		this.weaponPower = weaponPower;
	}

	//Getter/setters
	public int getWeaponPower() {
		return weaponPower;
	}

	public void setWeaponPower(int weaponPower) {
		this.weaponPower = weaponPower;
	}
}
