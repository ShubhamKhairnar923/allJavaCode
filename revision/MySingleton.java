package revision;

class MySingletoon1
{
	 static MySingletoon1 instance  = null;
	
	public int x = 10;
	
	private MySingletoon1()
	{
		
	}
	
	public static MySingletoon1 getInstance()
	{
		if(instance == null)
		{
			instance = new MySingletoon1();
		}
		return instance;
	}
}
public class MySingleton {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MySingletoon1 a = MySingletoon1.getInstance();
		MySingletoon1 b = MySingletoon1.getInstance();
		
		a.x = a.x+10;
		System.out.println("value of a.x= "+a.x);
		System.out.println("value of b.x= "+b.x);
		
		System.out.println(a.hashCode());
		System.out.println(b.hashCode());

	}

}
