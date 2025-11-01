import java.util.Random;

public class RockPaperSci{

    public static void main(String[] args){
        String[] random = new String[]{"Rock","Paper","Scissors"};
        Random r = new Random();
        int x = r.nextInt(0,3);
        String opponent = random[x];
        System.out.println(opponent);

    }
}