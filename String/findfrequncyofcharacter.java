
import java.util.HashMap;

public class findfrequncyofcharacter{
    public static void main(String[] args) {
        String str="banana";
        HashMap<Character,Integer>hm=new HashMap<>();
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
            System.out.println(ch+" "+hm.get(ch));
        }

    }
}