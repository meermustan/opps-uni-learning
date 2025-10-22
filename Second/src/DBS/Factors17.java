package DBS;

import java.util.Scanner;

public class Factors17 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter number for factor: ");
		int a = s.nextInt();
		int count = 1;
		for (int i = 1; i < a; i++) {
			if(a % i == 0) {
				count++;
			}
		}
		System.out.print("The factor of " + a + " are : " + count);
		
	}

}
