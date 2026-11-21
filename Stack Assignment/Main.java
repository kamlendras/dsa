public class Main {

    public static void main(String[] args) {
        Stack s = new Stack();

        s.push(10);
        System.out.println("10 inserted");
        s.push(20);
        System.out.println("20 inserted");
        s.push(30);
        System.out.println("30 inserted");

        s.display();
        System.out.println("Peek: " + s.peek());
        System.out.println(s.pop() + " removed");
        s.display();
        System.out.println("Size: " + s.size());
        System.out.println("isEmpty: " + s.isEmpty());
        System.out.println(s.pop() + " removed");
        System.out.println(s.pop() + " removed");
        System.out.println("isEmpty: " + s.isEmpty());
        s.pop();

        // extra questions
        System.out.println();
        System.out.println("Reverse of hello: " + reverseString("hello"));
        System.out.println("madam palindrome? " + isPalindrome("madam"));
        System.out.println("hello palindrome? " + isPalindrome("hello"));

        Stack t = new Stack();
        for (int i = 1; i <= 5; i++) {
            t.push(i);
        }
        System.out.print("Stack: ");
        t.display();
        System.out.println("Middle: " + t.middle());

        Stack r = reverseStack(t);
        System.out.print("Reversed stack: ");
        r.display();
    }

    static String reverseString(String str) {
        Stack st = new Stack();
        for (int i = 0; i < str.length(); i++) {
            st.push(str.charAt(i));
        }
        String rev = "";
        while (!st.isEmpty()) {
            rev = rev + (char) st.pop();
        }
        return rev;
    }

    static boolean isPalindrome(String str) {
        str = str.toLowerCase();
        return str.equals(reverseString(str));
    }

    static Stack reverseStack(Stack old) {
        Stack temp = new Stack();
        while (!old.isEmpty()) {
            temp.push(old.pop());
        }
        return temp;
    }
}
