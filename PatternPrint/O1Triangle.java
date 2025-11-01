package PatternPrint;

public class O1Triangle {
    public static void O_1Triangle(int n) {
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i ; j++){
                if((i+j)%2==0){
                    System.out.print(1+" ");
                }
                else {
                    System.out.print(0+" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        O_1Triangle(5);
    }
}