import SulthanLibrary.stack.EmptyStackException;
import SulthanLibrary.stack.SulthanStack;

public class MainStack {
    public static void main(String[] args) {
        SulthanStack<String> stack = new SulthanStack<>();

        System.out.println("Initially empty   : " + stack.isEmpty());

        stack.push("Alpha");
        stack.push("Beta");
        stack.push("Gamma");

        System.out.println("Stack content     : " + stack);
        System.out.println("Size              : " + stack.size());
        System.out.println("Peek top          : " + stack.peek());

        System.out.println("Popped            : " + stack.pop());
        System.out.println("After pop         : " + stack + ", size=" + stack.size());

        stack.clear();
        System.out.println("After clear       : " + stack + ", empty=" + stack.isEmpty());

        stack.push("Reused");
        System.out.println("Reused stack      : " + stack + ", peek=" + stack.peek());
        stack.pop();

        try {
            stack.pop();
        } catch (EmptyStackException e) {
            System.out.println("Expected exception: " + e.getMessage());
        }

        SulthanStack<Integer> numbers = new SulthanStack<>();
        numbers.push(7);
        numbers.push(14);
        System.out.println("Integer stack     : " + numbers + ", pop=" + numbers.pop());
    }
}
