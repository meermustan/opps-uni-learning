package DBS;

import java.util.Scanner;

public class TypeConversion14 {

	public static void main(String[] args) {
		System.out.println("Enter number to convert into int : ");
		Scanner s = new Scanner(System.in);
		String a = s.nextLine();
		int i = Integer.parseInt(a);
		
		System.out.println("Converted int: "+ i * 1);
	}

}
