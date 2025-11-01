package Sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SelectionSort {
    
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,6,7,66,7,0,10};
        int idx = 0;
        System.out.println(Arrays.toString(selectionSort(arr, idx)));

        List<List<Integer>> list = new ArrayList<>();
        System.out.println(list.size());
    }



    public static int[] selectionSort(int[] arr, int idx){
        if(idx==arr.length-1){
            return arr;
        }
        int min = arr[idx];
        int minIdx = idx;
        for(int i=idx+1; i<arr.length; i++){
            if(min>arr[i]){
                min=arr[i];
                minIdx = i;
            }
        }
        int temp = arr[idx];
        arr[idx] = arr[minIdx];
        arr[minIdx]=temp;

        selectionSort(arr, idx+1);
        return arr;
    }

    public static int[] selectionSort2(int[] arr, int idx){
        for(int i=idx; i<arr.length-1; i++){
            int minIdx = i;
            for(int j=i+1; j<arr.length; j++){
                if(arr[j]<arr[minIdx]){
                    minIdx=j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx]=temp;
        }
        return arr;
    }
}
