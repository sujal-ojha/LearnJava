import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
        varArgs(1,3,4,5,5,6,7,9,88);
        varArgs2("c","ss","hh");
    }
     
    static void varArgs(int...x){
        int w =0;
        for(int i=0; i<x.length; i++){
            w+=x[i];
        }
        System.out.println(x.length);
        System.out.println(w);
        System.out.println(Arrays.toString(x));
    }
    static void varArgs2(String...x){
        System.out.println(Arrays.toString(x));
    }
}
