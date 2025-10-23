package superpackage;

public class SuperChild extends SuperParent {
	int x=10;
	public void display() {
		System.out.println(x);
		System.out.println(super.a);
	}
	

	public static void main(String[] args) {
		SuperChild sc=new SuperChild();
		sc.display();

	}

}
