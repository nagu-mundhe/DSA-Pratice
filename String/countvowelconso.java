public class countvowelconso{
    public static void main(String[] args) {
        String str="hello";
        int vowel=0;
        int consonant=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                 vowel++;
            }
            else{
              consonant++;
            }
        }
        System.out.println("vowel count is "+vowel);
        System.out.println("consonant count is "+consonant);
    }
}