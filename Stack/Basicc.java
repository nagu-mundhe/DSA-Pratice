import java.util.Stack;

public class Basicc{
    public static void main(String args[]){
        System.out.println("Helllo");
        Stack<Integer> stack=new Stack<>();
        stack.push(1);
        stack.push(10);
        stack.push(14);

        System.out.println(stack);
        System.out.println(stack.pop());
        System.out.println(stack.peek());
    }
}