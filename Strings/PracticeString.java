package Strings;

public class PracticeString {
    public static void main(String[] args) {
        String a = "101";
        System.out.println(a.charAt(0)+a.charAt(1));
        System.out.println((int)('1'-48));
        System.out.println((int)('D'-48));
        // int i=a.length();
        // int result=0;
        // int carry=0;
        // StringBuilder res = new StringBuilder();
        // while(i>=0){
        //     if(i==a.length()){
        //         result=96;
        //     }
        //     else{            
        //         result=a.charAt(i)+a.charAt(i);
        //     }

        //     if(result==96){
        //         res= res.insert(0,"0");
        //     }
        //     else if(result==97){
        //         res= res.insert(0,"1"+carry);
        //         carry=0;
        //     }
        //     else{
        //         res= res.insert(0,"1");
        //         carry++;
        //     }
        //     i--;
        // }
        
       // System.out.println(res);
      //  System.out.println(a.length()>b.length()?a.length() : b.length());
    }
}
