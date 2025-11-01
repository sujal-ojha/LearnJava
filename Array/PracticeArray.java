package Array;

public class PracticeArray {

    
    static public boolean searchMatrix(int[][] matrix, int target) {
        int start = 0;
        int end = matrix.length-1;
        int last = matrix[0].length-1;
        while(start<=end){
            int mid = (end+start)/2;

            if(matrix[mid][0]==target) return true;

            else if(target<matrix[mid][0]){
                if(mid==0 && target<matrix[mid][0]){
                    mid=-1;
                    break;
                }
                end = mid-1;
            }
            else{
                if(target<matrix[mid][last]) break;
                else if(mid==matrix.length-1 && target>matrix[mid][last]){
                    mid = -1;
                    break;
                }
                start = mid+1;
            }
        }
        return false;
    }
    public static void main(String[] args) {
    
    int [][] arr = {{3,4,5,7},{10,11,16,20},{23,30,34,60}};
    //System.out.println(arr[0].length);
       System.out.println(searchMatrix(arr,3));
    }   
}
