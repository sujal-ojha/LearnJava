package PatternPrint;
public class InvertedPyr {
    public static void invertedPyr(int n){
        for(int i=1; i<n; i++){
            for(int k=1; k<i; k++){
                System.out.print(" ");
            }
            for(int j=1; j<(n-i)*2; j++){
                System.out.print("*");
            }
            
            System.out.println();
        }
    }
    public static void main(String[] args) {
        invertedPyr(6);
    }
    
}
