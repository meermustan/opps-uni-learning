package DBS;

import java.util.Scanner;

public class NValues08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.println("Enter number: ");
		String a = s.nextLine();
		String b = a.concat(a);
		String c = a.concat(b);
		int aInt = Integer.parseInt(a);
		int bInt = Integer.parseInt(b);
		int cInt = Integer.parseInt(c);
		
		
		System.out.print(aInt+bInt+cInt);
	}

}
