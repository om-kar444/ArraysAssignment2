import java.util.Scanner;
//1)Convert the characters in array  to upper case

import java.util.Scanner;
public class pgm5 {
    public static void main(String[] args) {
        System.out.println("Enter the charachters :");
        Scanner sc = new Scanner(System.in);

        char[] arr = new char[10];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.next().charAt(0);
        }
        System.out.println("The characters are : ");
        for(char ch: arr){
            System.out.print(ch+" ");
        }
        for(int i=0;i<arr.length;i++) {

            char ch = arr[i];
            if ((ch >= 'a' && ch <= 'z')) {
                char upper = (char) (ch - 32);
                arr[i] = upper;
            }
        }
        System.out.println("The Upper case characters are : ");
        for(char ch: arr){
            System.out.print(ch+" ");
        }


    }
}
