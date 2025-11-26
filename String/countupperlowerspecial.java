public class countupperlowerspecial{
    public static void main(String[] args) {
        String str="Hello@123";
        int upper=0;
        int lower=0;
        int special=0;
        int number=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(Character.isLowerCase(ch)){
                lower++;
            }
            else if (Character.isUpperCase(ch)) {
                upper++;
            }
            else if(Character.isDigit(ch)){
                number++;
            }
            else{
                special++;
            }
        }
        System.out.println("upper "+upper);
        System.out.println("lower "+lower);
        System.out.println("Special "+special);
        System.out.println("number "+number);
    }
}