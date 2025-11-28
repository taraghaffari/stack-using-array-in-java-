import java.util.Arrays;
import java.util.Scanner;

class Stack1 {
    private int[] stack;
    private int top;

    public Stack1(int size) {
        stack = new int[size];
        top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int getSize() {
        return top + 1;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return -1;
        } else {
            return stack[top--];
        }
    }

    public void push(int value) {
        if (top == stack.length - 1) {
            System.out.println("Stack is full");
        } else {
            stack[++top] = value;
        }
    }
    public int getTop() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return -1;
        }
        return stack[top];
    }
    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOfRange(stack, 0, top + 1));
    }
}

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter stack capacity:");
        int capacity = scanner.nextInt();
        Stack1 stack = new Stack1(capacity);


        System.out.println("Enter up to " + capacity + " values (enter 0 to stop):");
        for (int i = 0; i < capacity; i++) {
            int x = scanner.nextInt();
            if (x == 0) {
                break;
            }
            stack.push(x);
        }
        while (true) {
            System.out.println("\nEnter operation (push, pop, gettop, isEmpty, getSize, show, exit):");
            String operation = scanner.next().trim().toLowerCase();

            if (operation.equals("push")) {
                System.out.println("Enter value:");
                int v = scanner.nextInt();
                stack.push(v);
                System.out.println("Stack after push: " + stack);
            } else if (operation.equals("pop")) {
                System.out.println("Popped value: " + stack.pop());
                System.out.println("Stack now: " + stack);
            } else if (operation.equals("gettop")) {
                System.out.println("Top value: " + stack.getTop());
            } else if (operation.equals("isempty")) {
                System.out.println("Is empty? " + stack.isEmpty());
            } else if (operation.equals("getsize")) {
                System.out.println("Size: " + stack.getSize());
            } else if (operation.equals("show")) {
                System.out.println("Current stack: " + stack);
            } else if (operation.equals("exit")) {
                System.out.println("finished");
                break;
            } else {
                System.out.println("Invalid operation");
            }
            System.out.println("Current top index = " + (stack.getSize() - 1));
        }
        scanner.close();
    }
}
