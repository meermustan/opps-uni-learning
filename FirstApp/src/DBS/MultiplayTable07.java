package DBS;

import java.util.Iterator;
import java.util.Scanner;

public class MultiplayTable07 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number for table : ");
		int a = scanner.nextInt();
		for (int i = 0; i < 11; i++) {
			System.out.println(a + "x" + i + "=" + a*i);
		}
	}
}
