import java.util.Scanner;
//Convert the String sin array to Upper case usin the toUpperCase Method
public class pgm7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Strings : ");

        String[] arr = new String[5];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.next();
        }

        System.out.println("The strings are : ");
        for (String str : arr) {
            System.out.println(str);
        }

        // Convert to uppercase
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i].toUpperCase();
        }

        System.out.println("After converting to uppercase:");

        for (String str : arr) {
            System.out.println(str);
        }
    }
}
