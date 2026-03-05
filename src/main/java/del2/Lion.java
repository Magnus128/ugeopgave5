package del2;

public class Lion extends Animal{
	public Lion(String name){
		super(name, 60);
	}

	@Override
	public int attack(){
		return 14;
	}
}
