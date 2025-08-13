package revision;

interface AA
{
	void methodA();
	void methodB();
}

class BB implements AA//impementation is hidden
{
	public void methodA() {
		System.out.println("Class BB method interface methodA");
	}
	
	public void methodB() {
		System.out.println("Class BB method interface methodB");
	}
}

class CC implements AA
{
	public void methodA() {
		System.out.println("Class CC method interface methodA");
	}
	
	public void methodB() {
		System.out.println("Class CC method interface methodB");
	}
}



public class Abstract {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AA a = new BB();
		a.methodA();
		a.methodB();
		
		AA a1 = new CC();
		a1.methodA();
		a1.methodB();


	}

}
