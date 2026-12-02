package MathsDSA;

public class SumOfDigits {
    static void main(String[] args) {
        int n = 12345;
        System.out.println(sum(n));
    }
    static int sum(int n){
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            int digits = n % 10;
            sum += digits;
            n /= 10;
        }
        return sum;
    }
}
