

public class removevowel{
    public static void main(String[] args) {
        String str="education";
        
       
        StringBuilder sb=new StringBuilder();
           StringBuilder sb1=new StringBuilder();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                 sb.append(ch);
            } 
            else{
                sb1.append(ch);
            }
        }
        System.out.println(sb1);
    }
}