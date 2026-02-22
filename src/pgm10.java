//Create an array of 5 names and print the names starting with the name A
public class pgm10{
    public static void main(String[] args){
        String[] arr={"Arun","Babita","amol","hemanth","Manoh","Akash"};
        for(int i=0;i<arr.length;i++){
            if((arr[i].charAt(0)=='A')||((arr[i].charAt(0)=='a'))){
                System.out.println(arr[i]);
            }
        }
    }
}
