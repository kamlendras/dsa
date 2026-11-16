import java.util.Stack;

public class RemoveAdjacentDuplicates {

    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();

        for (char c : s.toCharArray()) {
            if (!st.isEmpty() && st.peek() == c) {
                st.pop();
            } else {
                st.push(c);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (char c : st) {
            sb.append(c);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        RemoveAdjacentDuplicates obj = new RemoveAdjacentDuplicates();
        System.out.println(obj.removeDuplicates("abbaca"));
        System.out.println(obj.removeDuplicates("azxxzy"));
    }
}
