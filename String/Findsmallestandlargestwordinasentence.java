import java.util.ArrayList;

public class Findsmallestandlargestwordinasentence{
    public static void main(String[] args) {
        String s="Java is awesome language";
         String[] str = s.split(" ");
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        ArrayList<String> list = new ArrayList<>();
        String min1 = "";
        String max1 = "";
        for (int i = 0; i < str.length; i++) {
            str[i] = str[i].trim();
            if (!str[i].isEmpty()) {

                if (str[i].length() < min) {
                    min = str[i].length();
                    min1 = str[i];
                }

                if (str[i].length() > max || str[i].length()==max){
                    max = str[i].length();
                    max1 = str[i];
                }
            }
       
    }
        list.add(min1);
        list.add(max1);
       System.out.println(list);
    }
}