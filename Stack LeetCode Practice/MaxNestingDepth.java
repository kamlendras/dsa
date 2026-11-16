import java.util.Stack;

public class MaxNestingDepth {

    public int maxDepth(String s) {
        Stack<Character> st = new Stack<>();
        int max = 0;

        for (char c : s.toCharArray()) {
            if (c == '(') {
                st.push(c);
                max = Math.max(max, st.size());
            } else if (c == ')') {
                st.pop();
            }
        }
        return max;
    }

    public static void main(String[] args) {
        MaxNestingDepth obj = new MaxNestingDepth();
        System.out.println(obj.maxDepth("(1)+((2))+(((3)))"));
        System.out.println(obj.maxDepth("1+(2*3)/(2-1)"));
    }
}
