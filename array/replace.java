public class replace{
    public static void main(String[] args) {
        int arr[]={1,-2,3,-4,5};
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
                arr[i]=0;
            }
        }
        System.out.print("[");
        for(int i=0;i<arr.length;i++){
            if(i==arr.length-1){
                System.out.print(arr[i]);
                break;
            }
            System.out.print(arr[i]+",");
        }
        System.out.print("]");
    }
}