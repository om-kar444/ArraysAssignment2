public class pgm22{
    public static void main(String[] args){
        //Find the missing number in an array
        int[] arr={5,6,7,8,9,11};
        int min=arr[0];
        int max=arr[0];
        int actualSum=0;

        for(int num:arr){
            if(num<min) min=num;
            if(num>max) max=num;
            actualSum+=num;
        }
        int expectedSum = (max * (max + 1) / 2) - ((min - 1) * min / 2);

        System.out.println("The missinin number is :"+(expectedSum-actualSum));
    }
}
