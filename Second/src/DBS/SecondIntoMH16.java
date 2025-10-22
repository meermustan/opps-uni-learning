package DBS;

import java.util.Scanner;

public class SecondIntoMH16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.println("Enter seconds: ");
		int sec = s.nextInt();
		int hours = sec/3600;
		int secRemainAfterHours = sec % 3600;
		int minutes = secRemainAfterHours / 60;
		int seconds = secRemainAfterHours % 60;
		
		System.out.print(hours +":" + minutes +":" + seconds);
	}

}
