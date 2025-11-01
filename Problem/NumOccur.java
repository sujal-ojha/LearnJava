import java.util.Scanner;

public class NumOccur {
    public static void main(String[] args) {
        int occur = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = sc.nextInt();
        while(num>0){
           if(num%10==7) occur++;
           num/=10;
        }
        System.out.println("Number Occured "+occur+" times");
    }
}
