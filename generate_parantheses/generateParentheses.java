/*Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.
Example 1:
Input: n = 3
Output: ["((()))","(()())","(())()","()(())","()()()"] */

package generate_parantheses;

import java.util.ArrayList;
import java.util.List;

public class  generateParentheses {
    public List<String> generateParenthesis(int open, int close, String current, int n) {
        List<String> result = new ArrayList<>();
        if (current.length() == 2 * n) {
            result.add(current);
            return result;
        }
        if (open < n) {
            result.addAll(generateParenthesis(open + 1, close, current + "(", n));
        }
        if (close < open) {
            result.addAll(generateParenthesis(open, close + 1, current + ")", n));
        }
        return result;
    }
    public static void main(String[] args) {
        generateParentheses gp = new generateParentheses();
        List<String> result = gp.generateParenthesis(0, 0, "", 3);
        System.out.println(result);
    }
}