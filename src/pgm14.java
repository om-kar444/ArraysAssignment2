//Print the sum of the even index
//print the sum  of the odd index
public class pgm14{
    public static void main(String[] args){
        int sum=0;
        int sumOfOdd=0;
        int sumOfEven=0;
        int[] arr={1,2,3,4,5,6,7,8,9,10};
        for(int i=0;i<arr.length;i++){
            if(i%2==0){
                sumOfEven+=arr[i];
            }
            else if(i%2!=0){
                sumOfOdd+=arr[i];
            }
            sum+=arr[i];
        }
        System.out.println(sum);
        System.out.println(sumOfOdd);
        System.out.println(sumOfEven);

    }
}
