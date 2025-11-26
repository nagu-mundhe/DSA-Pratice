public class palindrome{
    public static void main(String[] args) {
        String str="madaM";
        boolean ispalindrome=true;
        int j=str.length()-1;
        for(int i=0;i<str.length()/2;i++){
            if(str.charAt(i)!=str.charAt(j)){
                    ispalindrome=false;
                    break;
            }
            j--;
        }
        System.out.println(ispalindrome);
    }

}