package DBS;

public class ReverseWord20 {

	public static void main(String[] args) {
		String i = "dsaf";
		StringBuilder s = new StringBuilder();
		for (int j = 0; j < i.length(); j++) {
			char subs = i.charAt(j);
			s.insert(0, subs);
		}
		System.out.print(s);

	}

}
