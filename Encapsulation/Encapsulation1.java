package Encapsulation;//method overriding

class Animal{
	
	public void makesound() { //method override
		
		System.out.println("Animal makesound");
	}
}

class Dog extends Animal{
	
	public void makesound() {
		System.out.println("Dog Makesound");
	}
	
}

class Cat extends Animal{
	
	public void makesound() {
		System.out.println("Cat Makesound");
	}
}



public class Encapsulation1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Animal animal1 = new Dog();
		Animal animal2 = new Cat();
		
		animal1.makesound();
		animal2.makesound();
		
		
		

	}

}
