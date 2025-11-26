public class findmaxmininarray{
    public static void main(String[] args) {
        int arr[]={3,9,1,7,5};
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
             if(arr[i]>max){
                 max=arr[i];
             }
             if(arr[i]<min){
                min=arr[i];
             }
        }
        System.err.println("Maximum element in the array"+max);
        System.err.println("Maximum element in the array"+min);

    }
}