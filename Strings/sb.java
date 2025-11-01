package Strings;

import java.util.Arrays;

public class sb{
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        sb.insert(0, '0');
        // sb.insert(7, '7');
        // sb.insert(6, '6');
        // sb.insert(4, '4');
        // sb.insert(3, '3');
        // sb.insert(5, '5');
        // sb.insert(2, '2');
        // sb.insert(1, '1');
        
        System.out.println(sb);

        convert("PAYPALISHIRING",3);

    }

    public static String convert(String s, int numRows) {
        if(numRows<=1 || s.length()==1) return s;

        int num = (s.length()/2 + 1);
        
        StringBuilder sb = new StringBuilder();
        int j=0;

        char arr[] = new char[s.length()];

        for(int i=0; i<numRows; i++){
             
            if(i==numRows-1){
                i=0;
                j++;
            }else{
                i++;
            }
        }

        // for(int i=0; i<numRows; i++){
        //     for(int j=0; j<num; j++){
        //         if(((2*j)+i)<s.length() && ((i+j)%(numRows-1)==0 || j%(numRows-1)==0 ))
        //         {
        //             char ch = s.charAt((2*j)+i);
        //             sb.append(ch);
        //         }
        //     }
        // }

        System.out.println(Arrays.toString(arr));
        return sb.toString();
    }
}