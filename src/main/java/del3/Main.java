package del3;

import java.util.ArrayList;

public class Main{

    public static void main(String[] args) {
        //Initialize objects
        Character player = new Character("Ragnar", "Warrior");
        Character enemy1 = new Character("Slime", 30, 10, 50, 30f);
        Character enemy2 = new Character("Slime", 30, 10, 50, 30f);
        Character enemy3 = new Character("Bandit Boss", "Rogue");
        enemy3.setXpReward(200);
        enemy3.setGoldReward(500);
        Item potion = new Item("Healing Potion", "consumable", 50);

        //Print character sheet
        player.printCharacterSheet();
        player.printInventory();
        System.out.println("---------------------------------------------");
        System.out.println();

        //Fight enemies
        System.out.println(player.getName() + " encountered " + enemy1.getName() + "!");
        player.fight(enemy1);
        System.out.println("---------------------------------------------");
        System.out.println();
        System.out.println(player.getName() + " encountered " + enemy2.getName() + "!");
        player.fight(enemy2);
        System.out.println("---------------------------------------------");
        System.out.println();

        //Attempt to buy potion
        if (player.removeGold(potion.getPrice())) {
            System.out.println("Bought potion!");
            player.getInventory().add(potion);
        } else{
            System.out.println("Not enough gold!");
        }
        player.printInventory();
        System.out.println("---------------------------------------------");
        System.out.println();

        //Attempt to drink potion
        if(player.getInventory().contains(potion)){
            player.getInventory().remove(potion);
            player.heal(50);
        }
        System.out.println("---------------------------------------------");
        System.out.println();

        //Attempt to level up
        if (player.levelUp()){
            System.out.println("Leveled up!");
            System.out.println("Level: " + (player.getLevel()-1) + " -> " + player.getLevel());
            System.out.println("Max HP: " + (player.getHealthMax()-10) + " -> " + player.getHealthMax());
            System.out.println("Strength: " + (player.getStrength()-1) + " -> " + player.getStrength());
        } else {
            System.out.println("Need more Xp");
        }
        System.out.println("---------------------------------------------");
        System.out.println();

        //Boss fight
        System.out.println(player.getName() + " encountered " + enemy3.getName() + "!");
        player.fight(enemy3);
        System.out.println("---------------------------------------------");
        System.out.println();

        //Attempt to level up
        if (player.levelUp()){
            System.out.println("Leveled up!");
            System.out.println("Level: " + (player.getLevel()-1) + " -> " + player.getLevel());
            System.out.println("Max HP: " + (player.getHealthMax()-10) + " -> " + player.getHealthMax());
            System.out.println("Strength: " + (player.getStrength()-1) + " -> " + player.getStrength());
        } else {
            System.out.println("Need more Xp");
        }
        System.out.println("---------------------------------------------");
        System.out.println();

        //Print character sheet
        player.printCharacterSheet();
    }

}
