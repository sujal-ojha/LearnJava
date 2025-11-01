public class GetSqrt {

    public static int mySqrt(int x) {
        x=x/100;
        double sqrt = 0;
        double start = 0;
        double end = x;
        while(start<end){
            sqrt=(start+end)/2;
            if(((int)(sqrt*sqrt))==x){
                return (int)sqrt*10;
            }
            else if(sqrt*sqrt<x){
                start = sqrt;
            }
            else{
                end = sqrt;
            }
        }
        return (int)sqrt*10;
    }

    public static void main(String[] args) {
        System.out.println(mySqrt(2147483647));
    }
}
