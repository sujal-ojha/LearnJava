package Recursion;

public class problem111 {
    public static void main(String[] args) {
        System.out.println(myPow(2,50));
    }

    public static int factorial(int n){
        if(n==1) return 1;
        return n*factorial(n-1);
    }

    public static double myPow(double x, int n){
        if(n==0) return 1;
        double res = 1;
        if(n%2==0){
            res = myPow(x, n/2)*myPow(x, n/2);
        } else {
            res = myPow(x, n/2)*myPow(x, n/2)*x;
        }
        return res;
    }
}
