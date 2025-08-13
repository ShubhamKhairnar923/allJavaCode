package revision;

class Animal2 
{
   Animal2()
   {
	   System.out.println("Animal constructor");
   }
}

class Cat2 extends Animal2
{
	Cat2(){
		super();
		System.out.println("Cat consructor");
	}
}

public class SuperKeywordConstructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Cat2 c = new Cat2();

	}

}
