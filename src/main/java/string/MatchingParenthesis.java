package string;

import java.util.Stack;

public class MatchingParenthesis {
    static void main() {
        String s = "()[{}";
        System.out.println(extracted(s));
        //extracted(s);
    }

    private static boolean extracted(String s) {
        Stack<Character> stack = new Stack<Character>();

        for(char c : s.toCharArray()) {
            if(c == '(') {
                stack.push(')');
            }
            else if(c == '{') {
                stack.push('}');
            }
            else if(c == '[') {
                stack.push(']');
            }
            else {
                if(stack.empty() || stack.pop() != c) {
                    System.out.println("No Matching");
                    return false;
                }
            }



        }
        return stack.empty();
    }
}
