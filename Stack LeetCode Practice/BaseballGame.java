import java.util.Stack;

public class BaseballGame {

    public int calPoints(String[] ops) {
        Stack<Integer> st = new Stack<>();

        for (String op : ops) {
            if (op.equals("+")) {
                int last = st.pop();
                int secondLast = st.peek();
                st.push(last);
                st.push(last + secondLast);
            } else if (op.equals("D")) {
                st.push(2 * st.peek());
            } else if (op.equals("C")) {
                st.pop();
            } else {
                st.push(Integer.parseInt(op));
            }
        }

        int sum = 0;
        for (int score : st) {
            sum += score;
        }
        return sum;
    }

    public static void main(String[] args) {
        BaseballGame obj = new BaseballGame();
        System.out.println(obj.calPoints(new String[]{"5", "2", "C", "D", "+"}));
        System.out.println(obj.calPoints(new String[]{"1", "C"}));
    }
}
