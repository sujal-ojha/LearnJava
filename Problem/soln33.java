import java.util.Arrays;

public class soln33 {
  
    public static void main(String[] args) {
        int arr[] = {1,2,2,2,6,6,6,7,10};
        removeDuplicates(arr);
    }

    public static int removeDuplicates(int[] nums) {
        int k = nums.length;
        int idx = 0;
        int[] arr = new int[k];
        arr[0]=nums[0];
        for(int i=0; i<k; i++){
            if(arr[idx]!=nums[i]){
                arr[++idx]=nums[i];
                // idx++;
            }
        }
        nums=arr;
        System.out.println(Arrays.toString(arr));
        return (idx+1);
 
}  
}
