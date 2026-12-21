package Arrays;

public class NumberOfZero {

     public static void main(String[] args) {

        int num = 14, count = 0;

        while(num > 0) {
            if(num % 2 == 0)
                num = num / 2;
            else
                num--;

            count++;
        }

        System.out.println(count);
    }
    
}
