package dsa;

public class BinaryToDecimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(binaryToDecimal("10010"));
	}
	
	
    public static int binaryToDecimal(String bin) {
    	
    	int lenght = bin.length();
    	int m = 1;
    	int res = 0;
    	
    	for(int i=lenght-1;i >= 0;i--) {
    		char lastCharchter = bin.charAt(i);
    		Integer lastBin = Integer.valueOf(String.valueOf(lastCharchter));
    		res = res + m * lastBin;
    		m = m * 2;
    	}
    	return res;
    }

}
