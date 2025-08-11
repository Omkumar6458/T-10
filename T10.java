import java.util.*;

public class T10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        












/*
 * 
 * 
 *  int t = sc.nextInt(); // number of test cases

        while (t-- > 0) {
            int m = sc.nextInt();
            int n = sc.nextInt();

            for (int i = m; i <= n; i++) {
                if (isPrime(i)) {
                    System.out.println(i);
                }
            }
            System.out.println(); // empty line after each test case
        }
        sc.close();
    }

    // Function to check if a number is prime
    static boolean isPrime(int num) {
        if (num < 2) return false;
        if (num == 2) return true;
        if (num % 2 == 0) return false;

        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) return false;
        }
        return true;
    }
 */


































        System.out.println("enter t ");
        int t = sc.nextInt(); // Number of test cases
        
        while (t-- > 0) {

             System.out.println("enter m & n");

            long m = sc.nextLong();
            long n = sc.nextLong();
          
            int limit = (int) Math.sqrt(n) + 1;
            boolean[] isPrimeSmall = new boolean[limit + 1];
            Arrays.fill(isPrimeSmall, true);
            isPrimeSmall[0] = isPrimeSmall[1] = false;
            
            for (int i = 2; i * i <= limit; i++) {
                if (isPrimeSmall[i]) {
                    for (int j = i * i; j <= limit; j += i) {
                        isPrimeSmall[j] = false;
                    }
                }
            }
            
        
            List<Integer> primes = new ArrayList<>();
            for (int i = 2; i <= limit; i++) {
                if (isPrimeSmall[i]) primes.add(i);
            }
            
          
            boolean[] isPrimeRange = new boolean[(int) (n - m + 1)];
            Arrays.fill(isPrimeRange, true);
            
            for (int prime : primes) {
                long start = Math.max(prime * prime, ((m + prime - 1) / prime) * prime);
                for (long j = start; j <= n; j += prime) {
                    isPrimeRange[(int) (j - m)] = false;
                }
            }
        
            if (m == 1) isPrimeRange[0] = false;
            
         
            for (int i = 0; i < isPrimeRange.length; i++) {
                if (isPrimeRange[i]) {
                    System.out.println(m + i);
                }
            }
            
            System.out.println(); 
        }
        
        sc.close();
    }
}
