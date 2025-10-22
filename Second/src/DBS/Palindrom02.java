package DBS;

import java.util.Scanner;

public class Palindrom02 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.print("Enter Number : ");
		String a = s.nextLine();
		StringBuilder sbuilder = new StringBuilder(a);
		String reversea = sbuilder.reverse().toString();
		System.out.print("Is palindrom number : "+ a.equals(reversea));	
	}

}
