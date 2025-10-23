package packageprotected1;

public class ProtectedMethod {
	
	protected void display()
	{
		System.out.println("invoke protected display method form packageprotected1");
	}
	

	public static void main(String[] args) {
		ProtectedMethod p=new ProtectedMethod();
		p.display();

	}

}
