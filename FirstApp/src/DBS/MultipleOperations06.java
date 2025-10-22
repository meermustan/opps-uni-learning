package DBS;

import java.util.Scanner;

public class MultipleOperations06 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int a = scanner.nextInt();
		int b = scanner.nextInt();
		int add = a+b;
		int minus = a-b;
		int mul = a*b;
		int devide = a/b;
		int mod = a % b;
		System.out.print(add + " " + minus + " " + mul+ " " + devide + " " + mod);
	}
}
