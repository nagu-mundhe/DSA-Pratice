public class subarraymaxsum{
    public static void main(String[] args) {
        int arr[]={-2,1,-3,-1,2,1,-5,4};
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                 sum=arr[i]+arr[j];
                 if(sum>max){
                    max=sum;
                 }
            }
        }
        System.out.println("Maximum sum is "+max);
    }
}