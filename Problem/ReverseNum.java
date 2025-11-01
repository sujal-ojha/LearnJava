import java.util.Scanner;

public class ReverseNum {

    public static void reverseNum(int num){
        int reversed=0;
        while(num>0){
            reversed=10*reversed+num%10;
            num/=10;
        }
        System.out.println(reversed);
    }
    public static void main(String[] args) {
        System.out.println("Enter the number : ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        reverseNum(num);
    }
}