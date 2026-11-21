class Stack {
    Node top;
    int size = 0;

    void push(int data) {
        Node n = new Node(data);
        n.next = top;
        top = n;
        size++;
    }

    int pop() {
        if (top == null) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int val = top.data;
        top = top.next;
        size--;
        return val;
    }

    int peek() {
        if (top == null) {
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;
    }

    boolean isEmpty() {
        return top == null;
    }

    int size() {
        return size;
    }

    void display() {
        Node temp = top;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null) {
                System.out.print(" -> ");
            }
            temp = temp.next;
        }
        System.out.println();
    }

    int middle() {
        if (top == null) {
            System.out.println("Stack is empty");
            return -1;
        }
        Node temp = top;
        for (int i = 0; i < size / 2; i++) {
            temp = temp.next;
        }
        return temp.data;
    }
}
