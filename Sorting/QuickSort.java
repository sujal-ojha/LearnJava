package Sorting;

import java.util.Arrays;

public class QuickSort {
    
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,6,7,66,7,0,10};
        quickSort(arr, 0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    public static void quickSort(int arr[], int low, int high){

        if(low>=high) return;

        int pivot = arr[low];
        int i = low;
        int j = high;

        while(i<j){
            while(arr[i]<=pivot && i<=high-1){
                i++;
            }
            while(arr[j]>pivot && j>=low+1){
                j--;
            }
            if(i<j){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;  
            }
        }
        int pIndex = j;
        
        int temp = arr[j];
        arr[j] = arr[low];
        arr[low] = temp;

        quickSort(arr, low, pIndex-1);
        quickSort(arr, pIndex+1, high);
    }

    
}
