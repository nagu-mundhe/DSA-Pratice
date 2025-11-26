public  class checksort{
     public static void main(String[] args) {
        int arr[]={1,3,2,4,5};
        boolean issort=true;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                issort=false;
            }
        }
        System.out.println(issort);
     }
}