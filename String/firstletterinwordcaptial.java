public class firstletterinwordcaptial{
    public static void main(String[] args) {
        String str="hello world from java";
        String result="";
        String[] arr=str.split(" ");
         for(int i=0;i<arr.length;i++){
           int n=arr[i].length();
           if(n>0){
             result=arr[i].substring(0, 1).toUpperCase()+arr[i].substring(1);
           }
           System.out.print(result+" ");
         }
         
    }
}