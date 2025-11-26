import java.util.*;
public class maxdiff{
    public static void main(String[] args) {
        int arr[]={2,3,10,6,4,8,1};
        int maxdiff=0;
        Arrays.sort(arr);
        maxdiff=Math.abs(arr[0]-arr[arr.length-1]);
        System.out.println(maxdiff);
        
    }
}