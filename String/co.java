public class compressString{
    public static void main(String[] args) {
        String str="aaabbcccc";
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<str.length();i++){
            int count=0;
           for(int j=i+1;j<str.length();j++){
              if(str.charAt(i)!=str.charAt(j)){
                    break;
              }
              else{
                count++;
              }
           }
           sb.append(str.charAt(i)+count);
        }
        System.out.print(sb);
    }
}