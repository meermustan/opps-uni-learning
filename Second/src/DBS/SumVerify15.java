package DBS;

import java.util.Scanner;

public class SumVerify15 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter first number: ");
		int i1 = s.nextInt();
		System.out.println("Enter second number: ");
		int i2 = s.nextInt();
		System.out.println("Enter third number: ");
		int i3 = s.nextInt();
		if(i1+i2 == i3) {
			System.out.print("The result is true");
		}else {
			System.out.print("The result is false");
		}
	}

}
