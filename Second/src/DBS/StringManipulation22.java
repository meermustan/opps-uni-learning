package DBS;

public class StringManipulation22 {

	public static void main(String[] args) {
		String s = "Python 3.0";
		StringBuilder newS = new StringBuilder();
		newS.append(s.substring(0, 7));
		newS.append("Tutorial");
		newS.append(s.substring(6, s.length()));
		System.out.print(newS);
	}

}
