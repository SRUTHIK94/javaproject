package accessmodifier;

public class PrivateClass {
	private void show()
	{
		System.out.println("private access specifier");
	}

	public static void main(String[] args) {
		PrivateClass obj=new PrivateClass();
		obj.show();

	}

}
