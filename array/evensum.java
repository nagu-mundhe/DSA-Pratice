public class evensum{
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        for(int i=0;i<arr.length-1;i++){
            int sum=0;
            for(int j=i+1;j<arr.length;j++){
                   sum=arr[i]+arr[j];
            if(sum%2==0){
                System.out.println(arr[i]+","+arr[j]);
            }
            }
        
        }
    }
}