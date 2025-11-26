
import java.util.*;
public class firstnonrepeatingch{
    public static void main(String[] args) {
        String s="swiss";
        LinkedHashMap<Character,Integer> hm=new LinkedHashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(hm.containsKey(ch)){
                hm.put(ch,hm.get(ch)+1);
            }
            else{
                hm.put(ch,1);
            }
        }
        for(Character ch:hm.keySet()){
            if(hm.get(ch)==1){
                System.out.print(ch);
                break;
            }
        }

    }
}