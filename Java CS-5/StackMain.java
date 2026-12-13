// 4. Generic Stack Implementation //
import java.util.ArrayList;

class Stack<T> {
    private ArrayList<T> list = new ArrayList<> ();
    
    public void push(T item) {
        list.add(item);
        System.out.println("Pushed: " + item);
    }

    public T pop() {
        if(isEmpty()) {
            System.out.println("Stack is empty! Unable to pop");
            return null; 
        }
        return list.remove(list.size() - 1);
    }

    
    public T peek() {
        if(isEmpty()) {
            System.out.println("Stack is empty! Unable to pop");
            return null; 
        }
        return list.get(list.size() - 1);
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }
}

public class StackMain {
    public static void main(String[] args) {

        System.out.println("  Integer Stack  ");
        Stack<Integer> i = new Stack<>();

        i.push(30);
        i.push(20);
        i.push(10);

        System.out.println("Top element (peek): " + i.peek());
        System.out.println("Popped: " + i.pop());
        System.out.println("Popped: " + i.pop());
        System.out.println("Popped: " + i.pop());

        i.pop();
        i.isEmpty();

        System.out.println();

        System.out.println("  String Stack ");
        Stack<String> s = new Stack<>();

        s.push("Apple");
        s.push("Banana");
        s.push("Mango");

        System.out.println("Top element (peek): " + s.peek());
        System.out.println("Popped: " + s.pop());
        System.out.println("Popped: " + s.pop());
        System.out.println("Is Stack empty: " + s.isEmpty());

        s.pop();
    }
}
