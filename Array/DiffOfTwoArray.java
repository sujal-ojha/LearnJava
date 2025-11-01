package Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class DiffOfTwoArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 3, m = 1;
        int[] arr = new int[n];
        
        int[] arr2 = new int[m];
        System.out.println("enter values of first array");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter values of second array");
        for(int i=0; i<arr2.length; i++){
            arr2[i]=sc.nextInt();
        }
       
        int[] diff = new int[n]; //becoz first array is bigger

        int i=n-1;
        int j=n-1;
        int k=m-1;
        int c=0;
        while(i>0){
            int d=c;
            int arr2Val= k>=0 ? arr2[k] : 0;
            if(arr[j]<=arr2Val){
                arr[j]+=10;
                c=1;
            } 

            diff[i]=arr[j]-arr2Val-d;
            d--;
            i--;
            j--;
            k--;
        }
        System.out.println(Arrays.toString(diff));
        int idx=0;
        while(idx<diff.length){
            System.out.println(diff[idx]);
            idx++;
        }
    }
}
