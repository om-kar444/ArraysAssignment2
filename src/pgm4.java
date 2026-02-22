//1)Store 5 subjects marks in an array and calculate the total marks
//2)From the above marks in array , calculate the average marks
public class pgm4{
    public static void main(String[] args){
        int[] arr={20,30,40,50,60};
        int sum=0;
        int avg=0;
        for(int num : arr){
            sum+=num;
        }
        System.out.println(sum);
        System.out.println(sum/5);
    }
}