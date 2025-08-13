package Inharitance;

class Animal{
	
	public Animal getAnimal(String name) {
		return this;
	}
}

class Dog extends Animal{
	
	public Dog getAnimal(String name) {
      return this;
}
	
	
}

public class Sample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dog obj = new Dog();
		System.out.println(obj.getAnimal("Shubham"));
		

	}
}
