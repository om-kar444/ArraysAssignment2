public class pgm15 {
    public static void main(String[] args) {
        //take an array of 10 integers . Count how many numbers are divosible by 3 and 5
        int[] arr={1,2,3,4,5,6,7,8,9,10};
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%3==0 || arr[i]%5==0){
                count++;
            }
        }
        System.out.println(count);
    }
}
