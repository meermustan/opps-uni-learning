package DBS;

public class AddDigit28 {
    public static void main(String[] args) {
        int number = 9875; // you can change this to test with other numbers
        int result = addUntilSingleDigit(number);
        System.out.println("The single digit result is: " + result);
    }

    public static int addUntilSingleDigit(int n) {
        while (n >= 10) { 
            int sum = 0;
            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }
            n = sum;
        }
        return n;
    }
}
