package Strings;

import java.util.Arrays;;

public class ProblemYt {
    public static void main(String[] args) {
        String str = "hello i am";

        StringBuilder sb = new StringBuilder(str);
        int len=sb.length();

        String[] rev = str.split(" ");
        StringBuilder sb1 = new StringBuilder();

        for(int i=0; i<rev.length; i++){
            sb1.append(rev[rev.length-1-i]+" ");
        }
        System.out.println(sb1);

        
        for(int i=0; i<len/2; i++){
            char ch = sb.charAt(i);
            sb.setCharAt(i, sb.charAt(len-1-i));
            sb.setCharAt(len-1-i, ch);
        }
        System.out.println(sb.toString());
    }
}
