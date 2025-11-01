package PatternPrint;

import java.util.Scanner;

public class BarChart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of values in bar ");
        int[]arr = new int[sc.nextInt()];
        System.out.println("Enter values in bar ");
        int max=0; //Since bar would not be in negative
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
            if(arr[i]>max){
                max=arr[i];
            }
        }
        for(int i=0; i<max; i++){
            for(int j=0; j<arr.length; j++){
                if(max-i<=arr[j]){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
