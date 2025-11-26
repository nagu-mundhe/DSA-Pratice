
import java.util.ArrayList;
import java.util.HashSet;

public  class intersection{
    public static void main(String[] args) {
        int arr1[]={1,2,3,4};
        int arr2[]={3,4,5,6};
        ArrayList<Integer> list=new ArrayList<>();
        HashSet<Integer>hs1=new HashSet<>();
        for(int i=0;i<arr1.length;i++){
            hs1.add(arr1[i]);
        }
         HashSet<Integer>Intersection=new HashSet<>();
        for(int i=0;i<arr2.length;i++){
           if( hs1.contains(arr2[i])){
              Intersection.add(arr2[i]);
           }
        }
        System.out.println(Intersection);
        
    }
}