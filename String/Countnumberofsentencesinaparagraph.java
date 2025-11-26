import java.util.ArrayList;

public class Countnumberofsentencesinaparagraph{
    public static void main(String[] args) {
        String text="I love Java. It is fun. I code daily.";
         String[] str=text.split("[.!?]");
    
        int wordcount=0;
        int sentencecount=0;
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<str.length;i++){
            str[i]=str[i].trim();
            if(!str[i].isEmpty()){
                sentencecount++;
                 String str1[]=str[i].split(" ");
            wordcount=wordcount+str1.length;
            }
         
            
            }
        list.add(sentencecount);
        list.add(wordcount);
        System.out.println(list);
    }
}