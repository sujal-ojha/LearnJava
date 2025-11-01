import java.util.Scanner;

public class SwitchState {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();   

        switch (name) {
            case "Apple" :
                System.out.println("Red sweet fruit");
            
            case "Mango" :
                System.out.println("King of Fruits");
            default:
                System.out.println("Please enter a vslid fruit ");
        }    
        
    }
}
