import java.util.*;
import java.util.HashMap;
public class countfrequency{
    public static void main(String[] args) {
         int[] arr={1,2,2,3,3,3,3};
    HashMap<Integer,Integer>map=new HashMap<>();
    for(int i=0;i<arr.length;i++){
        if(map.containsKey(arr[i])){
            map.put(arr[i],map.get(arr[i])+1);
        }
        else{
            map.put(arr[i],1);
        }
    }
    for(Integer k:map.keySet()){
        System.out.println(k+":"+map.get(k));
    }
    }
   
}