//Create an array of 5 integer and print all the element susing a for loop
import java.util.Scanner;
public class pgm1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.println("Enter the element : ");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        for(int num : arr){
            System.out.println(num);
        }

    }
}