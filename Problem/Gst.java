import java.util.Scanner;

public class Gst {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the price of pen : ");
        float pen = sc.nextFloat();
        System.out.print("Enter the price of pencil : ");
        float pencil = sc.nextFloat();
        System.out.print("Enter the price of eraser : ");
        float eraser = sc.nextFloat();
        float total = pen+pencil+eraser;
        System.out.println("\nBill\n");
        System.out.println("Total cost of items : " + total);
        float gst = ((18*total)/100);
        System.out.println("+ 18% Gst : "+ gst) ;
        System.out.println("Total bill : "+ (total + gst) );
      
    }
}
