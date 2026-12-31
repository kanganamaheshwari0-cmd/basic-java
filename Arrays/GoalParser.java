// package Strings;
package Arrays;

public class GoalParser {
    
    public static void main(String[] args) {

        String s = "G()(al)";
        s = s.replace("()", "o");
        s = s.replace("(al)", "al");

        System.out.println(s);
    }
}