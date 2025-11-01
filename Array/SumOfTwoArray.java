package Array;
import java.util.Arrays;
import java.util.Scanner;

public class SumOfTwoArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=3,m=2;
        int[] arr = new int[n];
        for(int val=0; val<n; val++){
            arr[val]=sc.nextInt();
        }

        int []arr2 = new int[m];
        for(int val=0; val<m; val++){
            arr2[val]=sc.nextInt();
        }

        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr2));

        int i = (n>m?n:m);

        int []sum = new int[i];
        int c = 0;
        i=i-1;
        n=n-1;
        m=m-1;
        while(i>=0){
            int d=c;
            if(n>=0){
                d=d+arr[n];
            }
            if(m>=0){
                d=d+arr2[m];
            }
            c=d/10;
            d=d%10;
            sum[i]=d;

            n--;
            m--;
            i--;
        }
        System.out.print(c+" ");
        System.out.println(Arrays.toString(sum));
    }
}
