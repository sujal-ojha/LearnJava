package PatternPrint;

public class SujalPattern {
    public static void main(String[] args) {
        int n = 5;
        int res = 1;
        for(int i=0; i<6; i++){
            int res2 = res;
            for(int j=5; j>=0; j--){
                if(res2>0){
                    System.out.print(res2 + " ");
                    res2-=j;
                } 
            }
            System.out.println();
            res+=n;
            n--;
        }
    }
}
