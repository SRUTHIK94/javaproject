package superpackage;

public class CarName extends Car{
	public void model() {
		System.out.println("Swift car");
	}
	public void color() {
		model();
		super.model();
	}

	public static void main(String[] args) {
		CarName cm=new CarName();
		//cm.model();
		cm.color();

	}

}
