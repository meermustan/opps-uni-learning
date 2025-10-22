package DBS;

public class StringConcat26 {

	public static void main(String[] args) {
		String str1 = "Python";
		String str2 = "Tutorial";
		if(str1.length() > 1 && str2.length()> 1) {			
			String newStr = str1 + str2.substring(1, str2.length());
			System.out.print(newStr);
		}else {
			System.out.print("Length must be greater then 1");
		}

	}

}
