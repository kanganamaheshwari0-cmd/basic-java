package Arrays;

public class smallestnumber {
    public static void main(String[] args) {

        int[] arr = { 4,3,2,1,0,5,6,7,8,9};

        int smallest = arr[0];

        for(int i = 1; i<arr.length; i++) {
            if(arr[i] < smallest) {
                smallest = arr[i];
            }
        }

        System.out.println(smallest);
    }
    
}
