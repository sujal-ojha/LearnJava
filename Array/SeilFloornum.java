package Array;

import java.util.Scanner;

public class SeilFloornum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {20,50,60,80,90,99};
        int num = sc.nextInt();
        int ceil = 0;
        int floor = arr.length-1;
        while(ceil<floor){
            int mid=(ceil+floor)/2;
            if(num==arr[mid]){
                ceil=arr[mid];
                floor=arr[mid];
                break;
            }
            else if(num>arr[mid]){
                ceil=mid+1;
            }
            else {
                floor=mid-1;
            }
            
        }
        ceil=floor-1;
        System.out.println("ceil "+arr[ceil]);
        System.out.println("floor "+arr[floor]);
;    }
}
