package Arrays;

public class EvenDigits {
    public static void main(String[] args) {

        int[] nums = {12, 345, 2, 666, 796, 82, 2, 72};
        int count = 0;

        for(int n : nums) {
            if(String.valueOf(n).length() % 2 == 0) {
                count++;
            }
        }

        System.out.println(count);
    }
}