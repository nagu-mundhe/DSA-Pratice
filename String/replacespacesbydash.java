public class replacespacesbydash{
    public static void main(String[] args) {
        String str="hello             world";
        String str1=str.replaceAll(" ", "_");
        System.out.println(str1);
    }
}