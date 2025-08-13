package revision;

class A1
{
	final int x = 100;
	int y = 200;
}

public class FinalVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A1 a = new A1();
		int z = a.y = 200;
		System.out.println(z);
		a.x = 100;

	}

}
