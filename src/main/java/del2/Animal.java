package del2;

public abstract class Animal {
	private String name;
	private int energy;

	public Animal(String name, int energy) {
		setName(name);
		setEnergy(energy);
	}

	public String getName() {return name;}
	public void setName(String name) {this.name = name;}
	public int getEnergy() {return energy;}
	public void setEnergy(int energy) {this.energy = energy;}

	public boolean isActive(){
		return energy > 0;
	}

	public abstract int attack();

	@Override
	public String toString(){
		return getClass().getSimpleName() + " \"" + name + "\" (energi: " + energy + ")";
	}

}
