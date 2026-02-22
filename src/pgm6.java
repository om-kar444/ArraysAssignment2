import java.util.Scanner;
//Convert the strings in arry to the Upper case without using the inbuilt methods
public class pgm6{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Strings : ");

        String[] arr = new String[5];

        // Input
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.next();
        }

        System.out.println("Original Strings:");
        for (String str : arr) {
            System.out.println(str);
        }

        // Manual conversion
        for (int i = 0; i < arr.length; i++) {

            String result = "";

            for (int j = 0; j < arr[i].length(); j++) {

                char ch = arr[i].charAt(j);

                // Convert only lowercase letters
                if (ch >= 'a' && ch <= 'z') {
                    ch = (char)(ch - 32);   // ASCII conversion
                }

                result = result + ch;
            }

            arr[i] = result;
        }

        System.out.println("After Converting to Uppercase:");
        for (String str : arr) {
            System.out.println(str);
        }
    }
}
