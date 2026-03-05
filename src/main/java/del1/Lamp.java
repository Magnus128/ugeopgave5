package del1;

public class Lamp {
	private int watt;
	private boolean isOn;

	public Lamp(int watt){
		setWatt(watt);
		isOn = false;
	}

	public int getWatt() {return watt;}
	public void setWatt(int watt) {this.watt = watt;}

	public void turnOn(){
		isOn = true;
	}

	public void turnOff(){
		isOn = false;
	}

	@Override
	public String toString(){
		return "watt=" + watt + ", isOn=" + isOn;
	}
}
