package PatternPrint;

public class PalindromPrmd {
    public static void palindromPyramid(int n){
        for(int i=1; i<=n; i++){
            for(int j=i; j<n; j++){
                System.out.print(" ");
            }
            for(int k=i; k>=1; k--){
                System.out.print(k+ "");
            }
            for(int l=2; l<=i; l++){
                System.out.print(l+ "");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        palindromPyramid(5);
    }
}