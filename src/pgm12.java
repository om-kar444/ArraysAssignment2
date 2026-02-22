public class pgm12 {
    public static void main(String[] args) {
        //Find the maximum and the minimum in the array
        int[] arr={3,7,1,9,4,11,6,20,8,2};
        int min=0;
        int max=0;
       for(int i=1;i<arr.length;i++){
            if(arr[i]>arr[max]){
                max=i;
            }
        }
        for(int i=1;i<arr.length;i++){
            if(arr[i]<arr[min]){
             min=i;
            }
        }
        System.out.println(arr[min]);
        System.out.println(arr[max]);
    }
}
