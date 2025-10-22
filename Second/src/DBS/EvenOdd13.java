package DBS;

import java.util.Scanner;

public class EvenOdd13 {

	public static void main(String[] args) {
		System.out.println("Enter number to check if even or odd : ");
		Scanner s = new Scanner(System.in);
		int a = s.nextInt();
		if(a%2 == 0) {
			System.out.println("1");
		}else {
			System.out.println("0");
		}
		
	}

}
