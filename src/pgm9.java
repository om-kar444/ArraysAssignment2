import java.util.Scanner;
//Countthe number of vovels , digits , and consonents , in an array of characters
public class pgm9{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Characters: ");
        char[] arr = new char[5];
        int vowel=0;
        int digits=0;
        int consonents=0;
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.next().charAt(0);
        }
        System.out.println();
        for(char ch : arr){
            System.out.print(ch+" ");
        }
        for(int i=0;i<arr.length;i++){
            char ch = arr[i];
            if(ch=='a'||ch=='A'||ch=='e'||ch=='E'||ch=='i'||ch=='I'||ch=='o'||ch=='O'||ch=='u'||ch=='U'){
                vowel++;
            }
            else if(ch>='0'&&ch<='9'){
                digits++;
            }
            else{
                consonents++;
            }

        }
        System.out.println();
        System.out.println("The number of vowels is : "+vowel);
        System.out.println("The number of digits is : "+digits);
        System.out.println("The number of the  consonents is :"+consonents);


    }
}