
import java.util.*;
public class basicqueue{
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);
        queue.add(11);
        queue.add(13);
        System.out.println(queue);
        System.out.println(queue.remove());
        System.out.println(queue.peek());


    }
}