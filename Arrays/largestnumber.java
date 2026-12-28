package Arrays;

public class largestnumber {
    public static void main(String[] args) {

        int[] arr = {25, 4, 75,95, 979,4};
        int largestt = arr[0];

        for(int i = 1; i<arr.length; i++) {
            if(arr[i] > largestt) {
                largestt = arr[i];
            }
        }

        System.out.println(largestt);
    }
    
}
