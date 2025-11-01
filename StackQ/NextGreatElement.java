package StackQ;
import java.util.Arrays;
import java.util.Stack;
public class NextGreatElement {
    public static void main(String[] args) {
        int [] arr = {1,3,7,0,9,7,9,0,8,3,8,0,188,9,0};
        int [] res = new int[arr.length];
        // for(int i=0; i<arr.length; i++){
        //     res[i] = -1;
        //     for(int j=i+1; j<arr.length; j++){
        //         if(arr[j]>arr[i]){
        //             res[i]=arr[j];
        //             break;
        //         }
        //     }
        // }
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(res));
        
        Stack <Integer> st = new Stack<>();
        
        for(int i=arr.length-1; i>=0; i--){
            while(!st.isEmpty() && arr[i]>=st.peek()){
                st.pop();
            }
            if(st.isEmpty()) res[i] = -1;
            else res[i]=st.peek();
            st.push(arr[i]);
        }

        System.out.println(Arrays.toString(res));

        st.clear();
        st.push(arr[0]);
        for(int i=1; i<arr.length; i++){
            while(!st.isEmpty() && arr[i]>=st.peek()){
                st.pop();
            }
            if(st.isEmpty()) res[i] = -1;
            else res[i]=st.peek();
            st.push(arr[i]);
        }

        System.out.println(Arrays.toString(res));
    }
}
