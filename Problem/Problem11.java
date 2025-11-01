public class Problem11 {

	public static void main(String[] args) {

		int arr[] = {1,1,2,3,3,4,4,5,5,6,6,7,7,8,8};
		
		int start = 0;
		int end = arr.length-1;
        int mid = (start+end)/2;
		while(start<=end){
			mid = (start+end)/2;
			if(mid<arr.length && mid>0) {
				if(arr[mid-1]!=arr[mid]) {
                    end = mid-1;
				} else if(arr[mid+1]!=arr[mid]){
                    start=mid+1;
                } else{
                    break;
                }
			} else{
                break;
            }
		}

        System.out.println(arr[mid]);

		pdi(5);
	
	}

	public static void pdi(int n){
		if(n==0) return ;
		System.out.print(n + " ");
		pdi(n-1);
		System.out.print(n + " ");
		
	}
}