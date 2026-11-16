import java.util.Stack;

public class RemoveOutermostParentheses {

    public String removeOuterParentheses(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder result = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (c == '(') {
                if (!st.isEmpty()) {
                    result.append(c);
                }
                st.push(c);
            } else {
                st.pop();
                if (!st.isEmpty()) {
                    result.append(c);
                }
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        RemoveOutermostParentheses obj = new RemoveOutermostParentheses();
        System.out.println(obj.removeOuterParentheses("(()())(())"));
        System.out.println(obj.removeOuterParentheses("()()"));
    }
}
