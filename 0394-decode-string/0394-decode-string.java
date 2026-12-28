
import java.util.*;

class Solution {
    public String decodeString(String s) {
        Stack<Integer> countStack = new Stack<>();
        Stack<String> stringStack = new Stack<>();

        String curr = "";
        int num = 0;

        for (char c : s.toCharArray()) {

            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            }

            else if (c == '[') {
                countStack.push(num);
                stringStack.push(curr);

                num = 0;
                curr = "";
            }

            else if (c == ']') {
                int k = countStack.pop();
                String prev = stringStack.pop();

                curr = prev + curr.repeat(k);
            }

            else {
                curr += c;
            }
        }

        return curr;
    }
}