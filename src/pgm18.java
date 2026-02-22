public class pgm18{
    public static void main(String[] args){
        //Create an array and count how many elements are prime numbers
        int[] arr={1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19};
        int prime=0;
        for(int i=0;i<arr.length;i++){
            int count=0;
            for(int j=1;j<=arr[i];j++){
                if(arr[i]%j==0){
                    count++;
                }
            }
            if(count==2){
                System.out.println(arr[i]+"is prime");
                prime++;
            }
        }
        System.out.println("The number of prime number is :"+prime);

    }
}