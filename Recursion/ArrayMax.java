package Recursion;

import java.util.Arrays;

public class ArrayMax {
    public static void main(String[] args) {

        int arr[] = {1,2,3,4,6,7,66,7,0,10};
        bubbleSort(arr, 0);
        System.out.println(Arrays.toString(arr));

    }

    public static int max(int arr[], int idx){
        if(idx==arr.length) return arr[arr.length-1]; 
        int next = max(arr,idx+1);
        return arr[idx]>next?arr[idx]:next;
    }


    public static int[] bubbleSort(int arr[], int idx) {
        for(int i=0; i<arr.length; i++){
            int id = i;
            for(int j=i+1; j<arr.length; j++){
                if(arr[id]>arr[j]){
                    id=j;
                }
            }
           if(id!=i){
            int temp = arr[i];
            arr[i] = arr[id];
            arr[id]=temp;
            }
        }
        return arr;
    }

    
}
