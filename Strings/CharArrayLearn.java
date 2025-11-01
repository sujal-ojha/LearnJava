package Strings;

import java.util.Arrays;

public class CharArrayLearn {
    public static void main(String[] args) {
        String s = "1234";
        System.out.println(s);
        char[] arr = s.toCharArray();
        System.out.println(arr);
        String xx=new String(arr );
        System.out.println(xx);
        String str=Arrays.toString(arr);
        char[] arr2 = str.toCharArray();
        System.out.println(arr2);

        // int[] arrr = {1,2,3,4,5,6,7};

    }
}
