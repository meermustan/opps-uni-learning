package DBS;

public class PowerFour01 {
	
	boolean isPowerFour(int num) {
		if(num <= 0) {
			return false;
		}
		while(num % 4 == 0) {
			num = num /4;
			System.out.println(num);
		}
		return num == 1;
	}

	public static void main(String[] args) {
		int num = 6;
		PowerFour01 s = new PowerFour01();
		boolean result = s.isPowerFour(num);
		System.out.print(result);
		System.out.print("Number is power or 4 is: "+result);
	}

}
 
 
