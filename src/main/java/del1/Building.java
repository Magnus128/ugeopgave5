package del1;

import java.util.ArrayList;

public class Building {
	private String name;
	private ArrayList<Room> rooms;

	public Building(String name){
		setName(name);
		this.rooms = new ArrayList<>();
	}

	public String getName() {return name;}
	public void setName(String name) {this.name = name;}

	public void addRoom(Room room){
		rooms.add(room);
	}

	public int getTotalLampCount(){
		int sum = 0;
		for (Room room : rooms){
			sum += room.getLampCount();
		}
		return sum;
	}

	public int getTotalWatt(){
		int sum = 0;
		for (Room room : rooms){
			sum += room.getTotalWatt();
		}
		return sum;
	}

	public void printBuilding(){
		System.out.println("====" + name + "====");
		System.out.println();
		for (Room room : rooms){
			room.printRoom();
			System.out.println();
		}
		System.out.print("Total: ");
		System.out.print(getTotalLampCount() + " lamper, " + getTotalWatt() + "W");
	}
}
