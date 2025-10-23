package superpackage;

public class SuperConstructorChild extends SuperConstructorParent{
	SuperConstructorChild()
	{
	super();
	System.out.println("child class constructor");
	}

	public static void main(String[] args) {
		SuperConstructorChild sc=new SuperConstructorChild();
	}

}
