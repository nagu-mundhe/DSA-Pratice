
import java.util.Scanner;

class arrayproduct{
    public static void main(String[] args) {
        // int arr[]={2,3,4};
        int arr[]=new int[3];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the element of array: ");
        for(int i=0;i<arr.length;i++){
           arr[i]=sc.nextInt();
        }
        int product=1;
        for(int i=0;i<arr.length;i++){
            product=product*arr[i];
        }
        System.out.println("Product of array: "+product);
    }
}