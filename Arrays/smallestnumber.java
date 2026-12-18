package Arrays;

public class smallestnumber {
    public static void main(String[] args) {

        int[] arr = {9,8,7,6,5,4,3,2};

        int smallest = arr[0];

        for(int i = 1; i<arr.length; i++) {
            if(arr[i] < smallest) {
                smallest = arr[i];
            }
        }

        System.out.println(smallest);
    }
    
}
