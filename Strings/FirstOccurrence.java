package Strings;

public class FirstOccurrence {
    
    public static void main(String[] args) {

        String haystack = "sadbutsad";

        String needle = "sad";

        int index = -1;

        for (int i = 0; i <= haystack.length() - needle.length(); i++) {

            if (haystack.substring(i,i + needle.length()).equals(needle)) {
                
                index = i;
                break;
            }
        }

        System.out.println(index);
    }
}
