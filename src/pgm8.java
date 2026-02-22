import java.util.Scanner;
//Countthe number of vovels , digits , and consonents , in an array of characters
public class pgm8{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Characters: ");
        char[] arr = new char[5];
        int vowel=0;
        int digits=0;
        int consonents=0;
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.next().charAt(i);
        }
        for(char ch : arr){
            System.out.println(ch);
        }


    }
}