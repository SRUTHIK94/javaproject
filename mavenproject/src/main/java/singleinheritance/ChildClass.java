package singleinheritance;

public class ChildClass extends ParentClass{
	public void food() {
		System.out.println("Child eats veggie food");
	}
	

	public static void main(String[] args) {
		
ChildClass c=new ChildClass();
c.eat();//Inherited from parent class
c.food();//inherited from child class
	}

}
