package Arrays;

public class Pangram {

     public static void main(String[] args) {

        String s = "thequickbrownfoxjumpsoverthelazydog";
        boolean flag = true;

        for(char c = 'a'; c <= 'z'; c++) {
            if(s.indexOf(c) == -1) {
                flag = false;
                break;
            }
        }

        System.out.println(flag);
    }
    
}
