package Array;

import java.util.Arrays;

public class InverseWithIndex {
    public static void main(String[] args) {
        int[] arr = {3,4,2,1,0};
        for(int i=0; i<arr.length; i++){
            int x = arr[i];
            arr[x] = i;
        }
        System.out.println(Arrays.toString(arr));
    }
}
