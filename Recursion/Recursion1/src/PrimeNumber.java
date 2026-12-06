public class PrimeNumber {
    public boolean isPrime(int n) {
        for (int i = 2; i*i < n; i++) {
            if (n % i == 0) {
                return false;
            } else {
                return true;
            }
        }
    }
}
