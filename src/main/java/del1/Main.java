package del1;

public class Main {
	static void main() {
		Building building = new Building("Villa Fleuriane");

		Room livingRoom = new Room("Stue");
		livingRoom.addLamp(new Lamp(6));
		livingRoom.addLamp(new Lamp(29));
		livingRoom.addLamp(new Lamp(18));
		livingRoom.addWindow(new Window(220, 200));

		Room masterBedroom = new Room("Soveværelse");
		masterBedroom.addLamp(new Lamp(10));
		masterBedroom.addLamp(new Lamp(18));
		masterBedroom.addWindow(new Window(40, 60));

		Room towerRoom = new Room("Tårnværelse");
		towerRoom.addLamp(new Lamp(20));
		towerRoom.addLamp(new Lamp(6));
		towerRoom.addLamp(new Lamp(13));
		towerRoom.addWindow(new Window(50, 70));

		Room kitchen = new Room("Køkken");
		kitchen.addLamp(new Lamp(6));
		kitchen.addLamp(new Lamp(6));
		kitchen.addLamp(new Lamp(6));
		kitchen.addLamp(new Lamp(23));
		kitchen.addWindow(new Window(40,60));

		building.addRoom(livingRoom);
		building.addRoom(masterBedroom);
		building.addRoom(towerRoom);
		building.addRoom(kitchen);

		building.printBuilding();
	}
}
