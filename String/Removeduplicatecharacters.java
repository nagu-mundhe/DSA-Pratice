
import java.util.LinkedHashSet;

public class Removeduplicatecharacters{
    public static void main(String[] args) {
        String str="programming";
        LinkedHashSet<Character>hs=new LinkedHashSet<>();
        for(int i=0;i<str.length();i++){
            
                hs.add(str.charAt(i));
            
        } 
        System.out.println(hs);
    }
}