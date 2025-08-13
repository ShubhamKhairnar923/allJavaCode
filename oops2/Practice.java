package oops2;

class Character{
	
	Character(){
		
	}
	
	private int life=3 ,score=0;
	
	public void kicked() {
		score+=10;
		System.out.println(score);
	}
    public void punched() {
    	score+=5;
    	System.out.println(score);
	}
    
    public void stabbed() {
    	life-=1;
    	System.out.println(life);
    }
    
    public int displaylife() {
    return	this.life;
    }
    public int displayscore() {
    return	this.score;
    }
    
    

}

public class Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Character obj = new Character();
		obj.kicked();
		obj.stabbed();
		obj.punched();
		obj.stabbed();
		
		obj.displaylife();
		obj.displayscore();
		

	}

}
