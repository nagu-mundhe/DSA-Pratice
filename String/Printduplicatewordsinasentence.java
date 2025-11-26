
import java.util.HashMap;

public class Printduplicatewordsinasentence{
    public static void main(String[] args) {
        String str="This is a test is test";
        String[] arr=str.split(" ");
        HashMap<String ,Integer>hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(hm.containsKey(arr[i])){
                hm.put(arr[i],hm.get(arr[i])+1);
            }
            else{
                hm.put(arr[i],1);
            }
        }
        for(String s:hm.keySet()){
            if(hm.get(s)>1){
                System.out.print(s+" ");
            }
        }
    }
}