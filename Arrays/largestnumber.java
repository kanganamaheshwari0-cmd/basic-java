package Arrays;

public class largestnumber {
    public static void main(String[] args) {

        int[] arr = {25, 4, 7555,95, 9,4};
        int largest = arr[0];

        for(int i = 1; i<arr.length; i++) {
            if(arr[i] > largest) {
                largest = arr[i];
            }
        }

        System.out.println(largest);
    }
    
}
