package del1;

public class Window {
	private int widthCm;
	private int heightCm;

	public Window(int widthCm, int heightCm){
		setWidthCm(widthCm);
		setHeightCm(heightCm);
	}

	public int getWidthCm() {return widthCm;}
	public void setWidthCm(int widthCm) {this.widthCm = widthCm;}
	public int getHeightCm() {return heightCm;}
	public void setHeightCm(int heightCm) {this.heightCm = heightCm;}

	public int getAreaCm2(){
		return widthCm * heightCm;
	}

	@Override
	public String toString(){
		return "widthCm=" + widthCm + ", heightCm=" + heightCm;
	}
}
