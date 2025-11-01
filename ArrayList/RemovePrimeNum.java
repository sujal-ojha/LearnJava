package ArrayList;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RemovePrimeNum {

    static boolean isPrime(Integer num){
        for(int i=2; i<Math.sqrt(num); i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }

    static void removePrime(ArrayList<Integer> list){
        for(int i=list.size()-1; i>0; i--){
            if(isPrime(list.get(i))){
                list.remove(i);
            }
        }
    }

    public static void main(String[] args) {
        List<Integer> x = new ArrayList<>();
        x.add(3);
        x.add(5);
        System.out.println(x);
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0; i<6; i++){
            list.add(sc.nextInt());
        }

        System.out.println(list);
        removePrime(list);
        System.out.println(list);
    }
}
