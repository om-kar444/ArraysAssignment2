public class pgm20 {
    //Create an array of names , and print the only name s whic has the letters a and A
    public static   void main(String[] args){
        String[] arr={"Omkar","Hemanth","bhisheikh","Abhi","ksh","Shashank","Amol","soul"};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length();j++){
                char ch=arr[i].charAt(j);
                if(ch=='a'||ch=='A'){
                    System.out.println(arr[i]);
                }
            }

        }
    }
}
