public class pgm19{
    public static void main(String[] args){
        //Create an array put odd numbers and even numbers in a seperate arrays
        int[] arr={1,2,3,4,5,6,7,8,9};
        int[] evenArr=new int[7];
        int[] oddArr=new int[7];
        int oddIndex=0;
        int evenIndex=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0) evenArr[evenIndex++]=arr[i];
            if(arr[i]%2!=0) oddArr[oddIndex++]=arr[i];
        }
        System.out.println("The odd Array is :");
        for(int i=0;i<oddIndex;i++){
            System.out.print(oddArr[i]+" ");
        }
        System.out.println();
        System.out.println("The even Array is :");
        for(int i=0;i<evenIndex;i++){
            System.out.print(evenArr[i]+" ");
        }

    }
}

