package del2;

public class Contest {
	private Animal animal1;
	private Animal animal2;
	private int roundCount;

	public Contest(Animal animal1, Animal animal2){
		this.animal1 = animal1;
		this.animal2 = animal2;
		roundCount = 1;
	}

	public void playRound(){
		System.out.println("--- " + roundCount + "---");
		//animal1 angriber animal2
		animal2.setEnergy(animal2.getEnergy() - animal1.attack());
		System.out.print(animal1.getName() + " angriber " + animal2.getName() + " for " + animal1.attack() + "!");
		System.out.println(" (" + animal2.getName() + " har " + animal2.getEnergy() + " energi tilbage)");

		//animal2 angriber animal1
		animal1.setEnergy(animal1.getEnergy() - animal2.attack());
		System.out.print(animal2.getName() + " angriber " + animal1.getName() + " for " + animal2.attack() + "!");
		System.out.println(" (" + animal1.getName() + " har " + animal1.getEnergy() + " energi tilbage)");

		roundCount++;
	}

	public Animal getWinner(){
		if (animal1.isActive() && animal2.isActive()) return null;
		else if (animal1.isActive()) return animal1;
		else return animal2;
	}
}
