package Search;
public class LinearSearch {

    public static int linearSearch(int[]arr,int key){
        int i=0;
        while(i<arr.length){
            if(arr[i]==key){ return i;}
            i++;
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {4,3,55,67,10};
        int key = 10;
        int index = linearSearch(arr, key);
        if(index==-1){
            System.out.println("Key is Not Found");
        }
        else{
            System.out.println("Key is at Index : "+ index);
        }
    }
}
