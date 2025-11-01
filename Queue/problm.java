package Queue;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class problm {
    
    static ArrayList<Integer> maxOfSubarrays(int[] arr, int k) {
        int n = arr.length-k+1;
        ArrayList<Integer>  res = new ArrayList<>();
        
        Queue<Integer> q = new LinkedList<>();
        
        int temp = 0;
        
        for(int i=0; i<k; i++){
            if(arr[temp]<arr[i]) temp = i;
        }
        
        q.add(temp);
        
        for(int i=k; i<arr.length; i++){
            if(arr[q.peek()]<arr[i]) q.add(i);
        }
        
        //3 4 5 6
        for(int  i=0; i<n; i++){
            
            while(q.size()>0 && q.peek()<(i+k) ) temp=q.poll();
            
            if(temp>=i && temp<=i+k){
                res.add(arr[temp]);
            }
            
        }
        return res;
        
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 4, 5, 2, 3, 6};
        System.out.println(maxOfSubarrays(arr,3));
    }
}
