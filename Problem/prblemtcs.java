import java.util.Arrays;

public class prblemtcs {
    public static void main(String[] args) {
        
        //input [1 3 -1 -3 5 3 6 7]
        //k = 3 
        //outp 335567, retur teh array of largest numbers in teh subset of k

        int arr [] = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        funn(arr,k);
        System.out.println(Arrays.toString(funn(arr,k)));


    }

    static int[] funn(int arr[],int k){
        if(k>arr.length) return null;
        int len = arr.length-2;

        int ans[] = new int[len];


        

        for (int i=0; i<arr.length-k+1; i++){
            int max = arr[i];
            for (int j=i; j<i+k; j++){
                if(max<arr[j]){
                    max = arr[j];
                }

                ans[i]=max;
            }
        }
        return ans;
    }
    
}
