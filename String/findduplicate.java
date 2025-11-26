
import java.util.LinkedHashMap;

public class findduplicate{
    public static void main(String[] args) {
        String str="Programming";
        LinkedHashMap<Character,Integer>hm =new LinkedHashMap<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(hm.containsKey(ch)){
                hm.put(ch,hm.get(ch)+1);
            }
            else{
                hm.put(ch,1);
            }
        }
        for(Character ch:hm.keySet()){
            if(hm.get(ch)>1){
              System.out.println(ch);
            }
        }
    }
}