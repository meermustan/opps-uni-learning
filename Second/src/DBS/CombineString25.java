package DBS;

public class CombineString25 {
    public static void main(String[] args) {
        String str1 = "Python";
        String str2 = "Tutorial";
        String result;

        if (str1.length() == str2.length()) {
            System.out.println("Strings must not have the same length.");
            return;
        }

        String shortStr = (str1.length() < str2.length()) ? str1 : str2;
        String longStr = (str1.length() > str2.length()) ? str1 : str2;

        result = shortStr + longStr + shortStr;

        System.out.println(result);
    }
}
