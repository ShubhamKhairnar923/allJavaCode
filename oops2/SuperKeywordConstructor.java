package oops2;

class Animal1{
	
	Animal1(){
		System.out.println("Animal consu");
	}
}

class Cat extends Animal1{
	
	Cat(){
		super();
		System.out.println("Cat consu");
	}
}

public class SuperKeywordConstructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Cat c = new Cat();

	}

}
