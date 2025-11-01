package Array;

public class SubsetOfArray {
    public static void main(String[] args) {
        char[] arr = {'a','b','c'};
        int limit = (int)Math.pow(2, arr.length);
        for(int i=0; i<limit; i++){
            int temp = i;
            for(int j=0; j<arr.length; j++){
                int rem = temp%2;
                temp/=2;
                if(rem==0){
                    System.out.print("-");
                }
                else{
                    System.out.print(arr[j]);
                }
            }
            System.out.println();
        }
    }
}
