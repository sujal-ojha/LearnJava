import java.util.Arrays;

public class Learn2D {
    public static void main(String[] args) {
        String s = "Apalindromeisaword,phrase,number,orothersequenceofunitsthatcanbereadthesamewayineitherdirection,withgeneralallowancesforadjustmentstopunctuationandworddividers.";
        char arr[][] = new char[3][s.length()/3 +s.length()];
        
        

        for(int i=0; i<3; i++){
            for(int j=0; j<s.length()/3 +s.length(); j++){
                if(((2*j)+i)<s.length() && ((i+j)%2==0 || j%2==0 ))
                arr[i][j] = s.charAt((2*j)+i);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                sb.append(arr[i][j]);
            }
        }
        System.out.println(s.charAt(99));
        // System.out.println(Arrays.toString(arr[0]));
        // System.out.println(Arrays.toString(arr[1]));
        // System.out.println(Arrays.toString(arr[2]));
        //System.out.println(Arrays.toString(arr[3]));
       // System.out.println(Arrays.toString(arr[4]));


        System.out.println(sb);
    }
}
