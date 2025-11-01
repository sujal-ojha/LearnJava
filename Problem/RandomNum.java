import java.util.Random;

public class RandomNum {
    public static void main(String[] args) {
        Random random = new Random();
        for(int i=1; i<=40; i++){
            int num = random.nextInt(10);
            System.out.print(num);
            if(num>4) System.out.println(" BIG");
            else System.out.println(" SMALL");
        }
    }
}
