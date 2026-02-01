

package com.mycompany.pushpopqueuedequeue;

import java.util.*;

public class Pushpopqueuedequeue {

    static Scanner sc = new Scanner(System.in);

    // MODE FLAG
    static boolean unlimited = false;

    // ---------- FIXED SIZE ----------
    static int MAX;
    static String[] stack;
    static int top = -1;

    static String[] queue;
    static int front = 0, rear = -1, count = 0;

    // ---------- UNLIMITED ----------
    static ArrayList<String> uStack = new ArrayList<>();
    static LinkedList<String> uQueue = new LinkedList<>();

    public static void main(String[] args) {

        System.out.print("Enter container size (0 if unknown): ");
        MAX = sc.nextInt();

        if (MAX <= 0) {
            unlimited = true;
            System.out.println("Unlimited mode enabled.");
        } else {
            stack = new String[MAX];
            queue = new String[MAX];
        }

        int choice;
        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Stack Operations");
            System.out.println("2. Queue Operations");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> stackMenu();
                case 2 -> queueMenu();
                case 3 -> System.out.println("Program Terminated.");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 3);
    }

    // ================= STACK =================
    static void stackMenu() {
        int ch;
        do {
            System.out.println("\n--- STACK MENU ---");
            System.out.println("1. PUSH");
            System.out.println("2. POP");
            System.out.println("3. Display Stack");
            System.out.println("4. Back");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1 -> push();
                case 2 -> pop();
                case 3 -> displayStack();
            }
        } while (ch != 4);
    }

    static void push() {
        System.out.print("Enter element: ");
        String value = sc.next();

        if (unlimited) {
            uStack.add(value);
            displayStack();
        } else {
            if (top == MAX - 1) {
                displayStack();   // SHOW FIRST
                System.out.println("Stack Overflow! Cannot push " + value);
                return;
            }
            stack[++top] = value;
            displayStack();
        }
    }

    static void pop() {
        if (unlimited) {
            if (uStack.isEmpty()) {
                System.out.println("Stack Underflow!");
                return;
            }
            System.out.println("Popped: " + uStack.remove(uStack.size() - 1));
        } else {
            if (top == -1) {
                System.out.println("Stack Underflow!");
                return;
            }
            System.out.println("Popped: " + stack[top--]);
        }
        displayStack();
    }

    static void displayStack() {
        System.out.println("\nIndex\tElement");
        if (unlimited) {
            for (int i = uStack.size() - 1; i >= 0; i--)
                System.out.println(i + "\t" + uStack.get(i));
        } else {
            for (int i = top; i >= 0; i--)
                System.out.println(i + "\t" + stack[i]);
        }
    }

    // ================= QUEUE =================
    static void queueMenu() {
        int ch;
        do {
            System.out.println("\n--- QUEUE MENU ---");
            System.out.println("1. ENQUEUE");
            System.out.println("2. DEQUEUE");
            System.out.println("3. Display Queue");
            System.out.println("4. Back");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1 -> enqueue();
                case 2 -> dequeue();
                case 3 -> displayQueue();
            }
        } while (ch != 4);
    }

    static void enqueue() {
        System.out.print("Enter element: ");
        String value = sc.next();

        if (unlimited) {
            uQueue.add(value);
            displayQueue();
        } else {
            if (count == MAX) {
                displayQueue();  // SHOW FIRST
                System.out.println("Queue Overflow! Cannot enqueue " + value);
                return;
            }
            rear = (rear + 1) % MAX;
            queue[rear] = value;
            count++;
            displayQueue();
        }
    }


    static void dequeue() {
        if (unlimited) {
            if (uQueue.isEmpty()) {
                System.out.println("Queue Underflow!");
                return;
            }
            System.out.println("Dequeued: " + uQueue.removeFirst());
        } else {
            if (count == 0) {
                System.out.println("Queue Underflow!");
                return;
            }
            System.out.println("Dequeued: " + queue[front]);
            front = (front + 1) % MAX;
            count--;
        }
        displayQueue();
    }

    static void displayQueue() {
        System.out.println("\nIndex\tElement");
        if (unlimited) {
            for (int i = 0; i < uQueue.size(); i++)
                System.out.println(i + "\t" + uQueue.get(i));
        } else {
            int idx = front;
            for (int i = 0; i < count; i++) {
                System.out.println(idx + "\t" + queue[idx]);
                idx = (idx + 1) % MAX;
            }
        }
    }
}
