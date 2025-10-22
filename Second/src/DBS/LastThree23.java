package DBS;

public class LastThree23 {
    public static void main(String[] args) {
        String original = "Python 3.0";

        if (original.length() >= 3) {
            String lastThree = original.substring(original.length() - 3);
            String newString = lastThree + lastThree + lastThree + lastThree;
            System.out.println(newString);
        } else {
            System.out.println("The original string must be at least 3 characters long.");
        }
    }
}
