
import java.util.HashMap;
import javax.sound.sampled.SourceDataLine;

public class Anagram{
    public static void main(String[] args) {
        String str1="silent";
        String str2="listen";
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<str1.length();i++){
            if(hm.containsKey(str1.charAt(i))){
                hm.put(str1.charAt(i),hm.get(str1.charAt(i))+1);
            }
            else{
                hm.put(str1.charAt(i),1);
            }
        }

        for(int i=0;i<str2.length();i++){
              if(hm.containsKey(str2.charAt(i))){
                hm.remove(str2.charAt(i));
              }
        }
        if(hm.size()==0){
           System.err.println("String is Anagram");
        }
        else{
            System.err.println("String is not Anagram");
        }
        
    }
}