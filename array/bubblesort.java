public class bubblesort{
    public static void main(String[] args) {
        int arr[]={4,3,7,2,5};
        for(int i=0;i<arr.length-2;i++){
            for(int j=0;j<arr.length-i-2;j++){
                if(arr[j+1]<arr[j]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
    }
}