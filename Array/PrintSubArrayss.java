package Array;

public class PrintSubArrayss {
    public static void main(String[]args){
        char[] arr = {'a','b','c','d'};
        int [] ar = {1,2,3};
        int [][]x = new int[0][] ;
        System.out.println(x.length);
        for(int i=0; i<arr.length; i++){
            for(int j=i; j<arr.length; j++){
                for(int k=i; k<=j; k++){

                    System.out.print(arr[k] + " ");

                }
                System.out.println();
            }
        }
    }
}
