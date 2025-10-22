package DBS;

public class FirstLast27 {
    public static void main(String[] args) {
        String str1 = "Python";
        String str2 = "";

        String firstChar = (str1.length() > 0) ? str1.substring(0, 1) : "#";
        String lastChar = (str2.length() > 0) ? str2.substring(str2.length() - 1) : "#";

        String result = firstChar + lastChar;
        System.out.println(result);
    }
}
