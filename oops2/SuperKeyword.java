package oops2;

class Animal{
	
	void eat() {
		System.out.println("Eating...");
	}
}

class Dog extends Animal{
	
	void eat() {
		System.out.println("eating bread");
	}
	
	void bark() {
		
		System.out.println("barking...");
	}
	
	void work() {
		
//		eat();
		super.eat();
		bark();
	}
} 

public class SuperKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dog d = new Dog();
		d.work();

	}

}
