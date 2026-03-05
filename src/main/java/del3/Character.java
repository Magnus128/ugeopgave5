package del3;

import java.util.ArrayList;

public class Character {
	//Instance variables
	private String name;
	private int health;
	private int healthMax;
	private int strength;
	private int level = 1;
	private int xp = 0;
	private int xpReward;
	private boolean canLevelUp = false;
	private float gold = 0f;
	private float goldReward;
	private boolean alive = true;
	private String characterClass;
	private ArrayList<Item> inventory = new ArrayList<>();
	private Weapon weapon;
	private Armor headArmor;
	private Armor torsoArmor;
	private Armor legArmor;
	private Armor footArmor;
	private Armor handArmor;

	//Constructors
	public Character(String name, String characterClass){
		this.name = name;
		this.characterClass = characterClass;

		switch(characterClass){
			case "Warrior":
				health = 150;
				healthMax = 150;
				strength = 20;
				headArmor = new Armor("Warrior Helmet", "head", 2);
				torsoArmor = new Armor("Warrior Chainmail", "torso", 4);
				legArmor = new Armor("Warrior Leggings", "leg", 3);
				footArmor = new Armor("Warrior Boots", "foot", 1);
				handArmor = new Armor("Warrior Gloves", "hand", 1);
				weapon = new Weapon("Warrior Sword", "Melee", 2);
				break;
			case "Rogue":
				healthMax = 120;
				health = healthMax;
				strength = 18;
				headArmor = new Armor("Rogue Mask", "head", 1);
				torsoArmor = new Armor("Rogue Top", "torso", 3);
				legArmor = new Armor("Rogue Trousers", "leg", 2);
				footArmor = new Armor("Rogue Boots", "foot", 1);
				handArmor = new Armor("Rogue Gloves", "hand", 1);
				weapon = new Weapon("Rogue Dagger", "Melee", 2);
				break;
		}
	}

	public Character(String name, int healthMax, int strength, int xpReward, float goldReward){
		this.name = name;
		this.healthMax = healthMax;
		health = healthMax;
		this.strength = strength;
		this.xpReward = xpReward;
		this.goldReward = goldReward;
		characterClass = "Monster"; //monster

	}

	//Getters/setters
	public String getName(){
		return name;
	}
	public int getHealth(){
		return health;
	}
	public int getHealthMax(){
		return healthMax;
	}
	public int getStrength() {
		return strength;
	}
	public int getLevel(){
		return level;
	}
	public int getXp(){
		return xp;
	}
	public int getXpReward() {
		return xpReward;
	}
	public boolean isCanLevelUp() {
		return canLevelUp;
	}
	public float getGold(){
		return gold;
	}
	public float getGoldReward() {
		return goldReward;
	}
	public boolean isAlive(){
		return alive;
	}
	public String getCharacterClass() {
		return characterClass;
	}
	public ArrayList<Item> getInventory() {
		return inventory;
	}
	public Weapon getWeapon() {
		return weapon;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setHealth(int health) {
		this.health = health;
	}
	public void setHealthMax(int healthMax) {
		this.healthMax = healthMax;
	}
	public void setLevel(int level) {
		this.level = level;
	}
	public void setXp(int xp) {
		this.xp = xp;
	}
	public void setXpReward(int xpReward) {
		this.xpReward = xpReward;
	}
	public void setCanLevelUp(boolean canLevelUp) {
		this.canLevelUp = canLevelUp;
	}
	public void setGold(float gold) {
		this.gold = gold;
	}
	public void setGoldReward(float goldReward) {
		this.goldReward = goldReward;
	}
	public void setAlive(boolean alive) {
		this.alive = alive;
	}
	public void setCharacterClass(String characterClass) {
		this.characterClass = this.characterClass;
	}

    //Methods
	public void printCharacterSheet(){
		System.out.println("=== " + name + " (" + characterClass + ") ===");
		System.out.print("Level: " + level);
		System.out.print(" | Health: " + health + "/" + healthMax + " (" + getHealthPercentage() + "%)");
		System.out.print(" | XP: " + xp);
		System.out.print(" | Gold: " + gold);
		System.out.println();
		if (isHealthCritical()){
			System.out.println("WARNING: Need healing!!");
		}
	}

	public void takeDamage(int amount){
		System.out.println(name + " takes " + amount + " damage!");
		System.out.println("Health: " + health + " -> " + (health - amount));
		health -= amount;
		if (health <= 0) {
			alive = false;
			System.out.println(name + " died.");
		}
	}

	public void heal(int amount){
		int newHealth = health + amount;
		if(newHealth > healthMax){
			newHealth = healthMax;
		}
		System.out.println(name + " regains " + (newHealth - health) + " health!");
		System.out.println("Health: " + health + " -> " + newHealth);
		health = newHealth;
	}

	public void addGold(float amount){
		gold += amount;
		System.out.println("Gained " + amount + "gold!");
	}

	public boolean removeGold(float amount){
		if(amount <= gold){
			gold -= amount;
			return true;
		}
		return false;
	}

	public void addXp(int amount){
		xp += amount;
		System.out.println("Gained " + amount + "xp!");
		if (xp >= (100 * level)){
			canLevelUp = true;
			System.out.println("Level up available!");
		}
	}

	public boolean levelUp(){
		if(canLevelUp){
			level++;
			xp = 0;
			healthMax += 10;
			health = healthMax;
			strength++;
			return true;
		}
		return false;
	}

	public boolean isHealthCritical(){
		return health < (0.25 * healthMax);
	}

	public float getHealthPercentage(){
		return ((float) health / (float) healthMax) * 100;
	}

	public void addItem(Item item){
		inventory.add(item);
	}

	public void printInventory(){
		System.out.println("Inventory:") ;
		int itemCount = 0;
		for (Item item : inventory){
			System.out.println("- " + item);
			itemCount++;
		}
		System.out.println("(" + itemCount + " items in inventory)");
	}

	public int getTotalArmorRating(){
		int armorRating = 0;
		if (headArmor != null){
			armorRating += headArmor.getArmorRating();
		} else if (torsoArmor != null){
			armorRating += torsoArmor.getArmorRating();
		} else if (legArmor != null){
			armorRating += legArmor.getArmorRating();
		} else if (footArmor != null){
			armorRating += footArmor.getArmorRating();
		} else if (handArmor != null){
			armorRating += handArmor.getArmorRating();
		}
		return armorRating;
	}

	public void fight(Character opponent){
		//Calculate damage
		int outgoingDamage;
		int incomingDamage;
		if(weapon != null){
			outgoingDamage = strength + weapon.getWeaponPower() - opponent.getTotalArmorRating();
		} else {
			outgoingDamage = strength - opponent.getTotalArmorRating();
		}
		if(opponent.getWeapon() != null){
			incomingDamage = opponent.getStrength() + opponent.getWeapon().getWeaponPower() - getTotalArmorRating();
		} else {
			incomingDamage = opponent.getStrength() - getTotalArmorRating();
		}

		//Combat loop
		int round = 1;
		while(isAlive() && opponent.isAlive()){
			System.out.println("Round " + round + ":");
			opponent.takeDamage(outgoingDamage);
			if (!opponent.isAlive()) break;
			takeDamage(incomingDamage);
			round++;
		}
		System.out.println();

		//Determine winner
		if(isAlive()){
			System.out.println("Enemy defeated!");
			addXp(opponent.getXpReward());
			addGold(opponent.getGoldReward());
		} else {
			System.out.println(name + " was killed by: " + opponent.getName());
		}
	}
}
