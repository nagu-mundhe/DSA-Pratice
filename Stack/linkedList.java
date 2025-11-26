import java.util.LinkedList;

public class linkedlist {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        list.add("A");
        list.add("B");
        list.add("C");

        System.out.println(list);           // [A, B, C]

        list.addFirst("Start");
        list.addLast("End");

        System.out.println(list);           // [Start, A, B, C, End]

        list.remove("B");
        System.out.println(list);           // [Start, A, C, End]
    }
}
