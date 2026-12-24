package Arrays;

public class CountEvenNumber {

     public static void main(String[] args) {
        int[] a = {1, 2, 4, 5, 6,7,8};
        int count = 0;
        for(int n : a)
            if(n % 2 == 0) count++;
        System.out.println(count);
    }
    
}
