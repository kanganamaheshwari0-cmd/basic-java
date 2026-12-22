package Arrays;

public class SubtractProductandSumofDigits {

    public static void main(String[] args) {

        int n = 2344;
        int sum = 0;
        int product = 1;

        while(n > 0) {
            
            int d = n % 10;
            sum += d;
            product *= d;
            n /= 10;
        }

        System.out.println(product - sum);
    }
    
}
