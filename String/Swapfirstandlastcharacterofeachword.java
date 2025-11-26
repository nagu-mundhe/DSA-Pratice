public class Swapfirstandlastcharacterofeachword{
    public static void main(String[] args) {
        String str="hello world";
        String[] arr=str.split("\\s+");
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<arr.length;i++){
            if(arr[i].length()==0){
                 sb.append(arr[i]);        
            }
            else{
                sb.append(arr[i].charAt(arr[i].length()-1)).append(arr[i].substring(1,arr[i].length()-1)).append(arr[i].charAt(0));
            }
            sb.append(" ");
        }
        System.out.println(sb);
    }
}