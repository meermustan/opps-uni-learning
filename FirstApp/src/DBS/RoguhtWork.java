package DBS;

public class RoguhtWork {

	public static void main(String[] args) {
		int num = 151;
		int reversed = 0;
		int original = num;
		while(num != 0) {
			int digit = num%10;
			reversed = reversed * 10 + digit;
			num/=10;
		}
		if(original == reversed) {
			System.out.println("the given number is palindrome " + original);
		}else {
			System.out.println("the given number is not palindrom " + original);
		}
	}

}
