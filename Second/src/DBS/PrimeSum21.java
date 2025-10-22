package DBS;

public class PrimeSum21 {

    public static void main(String[] args) {
        int n = 100;
        int sumOfPrimes = calculatePrimeSum(n);
        System.out.println("Sum of prime numbers up to " + n + ": " + sumOfPrimes);
    }

    public static int calculatePrimeSum(int n) {
        int sum = 0;
        int i = 0;
        while(n > 0) {
        	if(isPrime(i)) {
        		sum += i;
        		n--;
        	}
        	i++;
        }
        return sum;
    }
    
    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true; 
    }
}
