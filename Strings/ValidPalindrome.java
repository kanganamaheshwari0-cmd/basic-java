package Strings;


public class ValidPalindrome {
    public static void main(String[] args) {

        String s = "madam";

        s = s.toLowerCase();

        int start = 0;
        int end = s.length() - 1;

        boolean palindrome = true;

        while (start < end) {

            if (s.charAt(start) != s.charAt(end)) {
                palindrome = false;
                break;
            }

            start++;
            end--;
        }

        System.out.println(palindrome);
    }
}
