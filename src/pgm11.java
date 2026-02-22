public class pgm11 {
    public static void main(String[] args) {
            //create an array of 10 integers and print the element present at index 3 and 7
        int[] arr ={1,2,3,4,5,6,7,8,9,10};
        for(int i=0;i<arr.length;i++){
            if(i==3||i==7){
                System.out.println(arr[i]);
            }
        }
    }
}
