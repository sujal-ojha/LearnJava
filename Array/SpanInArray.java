package Array;
import java.util.Scanner;

public class SpanInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[6];

        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int min=arr[0];
        int max=arr[0];
        
        for(int i=0; i<arr.length; i++){
            if(arr[i]<min) min=arr[i];
            if(arr[i]>max) max=arr[i];
        }
        System.out.println("max "+max);
        System.out.println("min "+min);
        System.out.println("Span " +(max-min));
        System.out.printf("%d is the Span",max-min);
        
    }
}
