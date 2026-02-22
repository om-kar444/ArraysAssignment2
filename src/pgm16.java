//print the names whaich have more tha 6 characters
public class pgm16{
    public static void main(String[] args){
        String[] arr={"omkar","Kurane","Manoj","Hemanth","Vaibhav","Abhisheik"};
        for(int i=0;i<arr.length;i++){
            String str=arr[i];
            if(str.length()>=6){
                System.out.println(str);
            }
        }
    }
}
