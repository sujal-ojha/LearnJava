package Sorting;

import java.util.Arrays;

public class MergeSort {

    
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,6,7,66,7,0,10};
        mergeSort(arr, 0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }

    public static void mergeSort(int arr[], int low, int high){
        if(low==high){
            return;
        }
        int mid = (low+high)/2; //for 9 elements 0+8 = 8 / 2 = 4
        mergeSort(arr, low, mid);
        mergeSort(arr, mid+1, high);
        merge(arr,low,mid,high);
    }

    public static void merge(int[] arr, int low, int mid, int high){
        if(low>=high) return;
        int n = high-low+1;
        int arr2[] =  new int[n];

        int left = low;
        int right = mid+1;

        n=0;

        while(left<=mid && right<=high){
            if(arr[left]<arr[right]){
                arr2[n]=arr[left];
                left++;
            } else if(arr[left]>=arr[right]){
                arr2[n]=arr[right];
                right++;
            }
            n++;
        }
        while(left<=mid){
            arr2[n]=arr[left];
            left++;
            n++;
        }
        while(right<=high){
            arr2[n]=arr[right];
            right++;
            n++;
        }
        for(int i=0; i<n; i++){
            arr[low]=arr2[i];
            low++;
        }
    }
}
