public class countposnos{
    public static void main(String[] args) {
        int arr[]={0,-2,3,0,5,-1};
        int positve=0;
        int negative=0;
        int zero=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                positve++;
            }
            else if(arr[i]<0){
                negative++;
            }
            else{
                zero++;
            }
        }
        System.out.println(positve+" "+negative+" "+zero);
        
    }
}