//sort the array of 0s and 1s
public class pgm27{
    public static void main(String[] args){
        int[] arr={1,0,0,1,0,1,0,1,1,0,1,0,1,0,1,0,1,1};
        int total=arr.length;
        int zeroes=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                zeroes++;
            }
        }
        System.out.println("The number of zeroes is :"+zeroes);
        System.out.println("The number if onees is :"+(total-zeroes));

        int index=0;
        for(int i=0;i<zeroes;i++){
            arr[index++]=0;
        }
        for(int i=index;i<arr.length;i++){

            arr[i]=1;
        }
        for(int num:arr){
            System.out.println(num);
        }
    }
}