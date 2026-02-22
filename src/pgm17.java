//Find How many times the given number is repated in an array
public class pgm17{
    public static void main(String[] args){
        int[] arr={1,2,3,4,5,6,7,6,8,6,9,0};
        int num=6;
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==num){
                count++;
            }
        }
        System.out.println("The number is repaeted "+count+" Times");
    }
}