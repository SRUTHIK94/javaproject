package accessmodifier;

public class PrivateMethod {
 private void show()
	{
		System.out.println("private access specifier");
	}
 
 private void show1()
	{
		System.out.println("public specifier");
	}

	public static void main(String[] args) {
	
		PrivateMethod obj=new PrivateMethod();
		obj.show();
		obj.show1();
	}

}
