public class pgm13 {
    public static void main(String[] args) {
        //Store 10 elements in an array and heck how any element are greater than 50
        int[] arr={1,2,3,4,56,78,98,23,45,56,454,56,345,2,23,12,3,4,56};
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>50){
                count++;
            }
        }
        System.out.println(count);
    }
}
