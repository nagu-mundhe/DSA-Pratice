public class rotate{
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        
        int n=arr.length;
        int result[]=new int[n];
        int d=2;
        d=d%n;
        int j=0;
        for(int i=d;i<n;i++){
              result[j]=arr[i];
              j++;
        }
        for(int i=0;i<d;i++){
            result[j]=arr[i];
            j++;
        }
        for(int i=0;i<n;i++){
            System.out.print(result[i]+" ");
        }
    }
}