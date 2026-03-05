package del2;

import java.util.ArrayList;

public class Main {
	static void main(String[] args){
		ArrayList<Animal> animals = new ArrayList<>();
		animals.add(new Lion("Simba"));
		animals.add(new Wolf("Moro"));
		animals.add(new Rabbit("Rabbit"));
		animals.add(new Wolf("Hokey"));

		Contest duel1 = new Contest(animals.get(0), animals.get(1));
		Contest duel2 = new Contest(animals.get(2), animals.get(3));

		System.out.println("==== DUEL 1 ====");
		System.out.println();
		while (duel1.getWinner() == null) {
			duel1.playRound();
			System.out.println();
		}
		System.out.println("Vinderen af duel 1 er " + duel1.getWinner() + "!");
		System.out.println();

		System.out.println("==== DUEL 2 ====");
		System.out.println();
		while (duel2.getWinner() == null) {
			duel2.playRound();
			System.out.println();
		}
		System.out.println("Vinderen af duel 2 er " + duel2.getWinner() + "!");
	}
}
