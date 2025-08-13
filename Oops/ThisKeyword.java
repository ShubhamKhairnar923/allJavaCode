package Oops;

class First{
	
	int num; //Instance variable;
	
	public void display(int num) {
		
		this.num = num;
		
//		System.out.println("instance varaible number is : "+this.num);
	}
		public String toString()
		{
			return ("instance varaible  is : "+this.num);
		}
	}


public class ThisKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		First d = new First();
		d.display(10);
		System.out.println(d);

	}

}
