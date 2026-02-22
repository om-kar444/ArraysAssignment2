public class pgm21 {
    //copy the elements of one array  another in reverse order
    public static void main(String[] args) {
        int[] arr1={1,2,3,4,5,6};
        int[] arr2=new int[arr1.length];
        int index=0;
        for(int i=arr2.length-1;i>=0;i--){
            arr2[index++]=arr1[i];
        }
        for (int num:arr2){
            System.out.println(num);
        }
    }
}
