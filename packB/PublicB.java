package packB;

import packA.PublicA;

public class PublicB {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		PublicA arobj = new PublicA();
		System.out.println(arobj.a);
		System.out.println(arobj.b);
		arobj.m1();
		arobj.display();

	}

}
