package Arrays;

public class FindLargestNumber {

    public static void main(String[] args) {
        int[] a = {2, 8, 4, 6};
        int max = a[0];
        for(int n : a)
            if(n > max) max = n;
        System.out.println(max);
    }
    
}
