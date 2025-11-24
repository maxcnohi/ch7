public class PrimeFactors {    
    public static boolean[] sieve(int n) {
        boolean[] A = new boolean[n];
        for (int i = 2; i < n; i++) {
            A[i] = true;
        }        
        for (int i = 2; i < n; i++) {
            if (A[i]) {
                for (int j = i * 2; j < n; j += i) {
                    A[j] = false;
                }
            }
        }        
        return A;
    }
    
    public static boolean arePrimeFactors(int n, int[] factors) {
        boolean[] primes = sieve(n);
        int product = 1;
        for (int i = 0; i < factors.length; i++) {
            if (!primes[factors[i]]) return false;
            product = product * factors[i];
        }
        return product == n;
    }
    
    public static void main(String[] args) {
        int[] testa = {2, 3, 5};
        int[] testb = {2, 2, 2, 3};
        System.out.println(arePrimeFactors(30, testa));
        System.out.println(arePrimeFactors(24, testb));
    }
}