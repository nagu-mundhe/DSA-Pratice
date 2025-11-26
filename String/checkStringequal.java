public class checkStringequal{
    public static void main(String[] args) {
        String str1="Hello";
        String str2="hello";
        System.out.println("Ignoring Case: "+str1.equalsIgnoreCase(str2));
        System.out.println("Without Ingonore Case: "+str1.equals(str2));
    }
}