package del1;
import java.util.ArrayList;

public class Room {
	private String name;
	private ArrayList<Lamp> lamps;
	private ArrayList<Window> windows;

	public Room(String name){
		setName(name);
		this.lamps = new ArrayList<>();
		this.windows = new ArrayList<>();
	}

	public String getName() {return name;}
	public void setName(String name) {this.name = name;}

	public void addLamp(Lamp lamp){
		lamps.add(lamp);
	}

	public void addWindow(Window window){
		windows.add(window);
	}

	public int getLampCount(){
		return lamps.size();
	}

	public int getWindowCount(){
		return windows.size();
	}

	public int getTotalWatt(){
		int sum = 0;
		for (Lamp lamp : lamps){
			sum += lamp.getWatt();
		}
		return sum;
	}

	public int getTotalWindowArea(){
		int sum = 0;
		for (Window window : windows){
			sum += window.getAreaCm2();
		}
		return sum;
	}

	public void printRoom(){
		System.out.println(name + " (" + getLampCount() + " lamper, " + getWindowCount() + " vinduer)");

		System.out.print("	Lamper: ");
		for (Lamp lamp : lamps){
			System.out.print(lamp.getWatt() + "W");
			if (lamp != lamps.getLast()) System.out.print(", ");
		}
		System.out.println(" (total: " + getTotalWatt() + "W)");

		System.out.print("	Vinduer: ");
		for (Window window : windows){
			System.out.print(window.getWidthCm() + "x" + window.getHeightCm() + "cm");
			if (window != windows.getLast()) System.out.print(", ");
		}
		System.out.println(" (total: " + getTotalWindowArea() + "cm^2)");
	}
}
