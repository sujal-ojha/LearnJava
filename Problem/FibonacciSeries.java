public class FibonacciSeries {


    public static int fibonacci(int x) {
        if(x<0){
            System.out.println(0);
            return 0;
        }
        else{
            System.out.print(fibonacci(x-1)+fibonacci(x-2));
            return fibonacci(x-1)+fibonacci(x-2);
        }

    }
    public static void main(String[] args) {
        int n = 10;
        int a = 1;
        int b = 0;
        int num = 0;
        // 0 1 1 2 3 5 8 13 21
        while(n>0){
            System.out.print(num+" ");
            b = a;
            a = num;
            num=a+b;
            n--;
        }
        fibonacci(10);
    }
}
