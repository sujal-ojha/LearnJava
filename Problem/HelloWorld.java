public class HelloWorld {

    public static int divide(int dividend, int divisor) {
        
        long divid = dividend;
        long divis = divisor;
        
        divid = divid>-divid?divid:-divid;
        divis = divis>-divis?divis:-divis;

        
        int quotient = 0;

        if(dividend<0 ^ divisor<0){
            while(divid>=0){
            divid-=divis;
            quotient--;
            }
            return (quotient+1); 
        }
        while(divid>0){
            divid-=divis;
            quotient++;
        }
        return (quotient-1);   

    }

    public static void main(String[] args) {
        System.out.println(divide(-2147483648,-1));
    }
}
