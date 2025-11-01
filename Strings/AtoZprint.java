package Strings;


public class AtoZprint {
    public static void main(String[] args) {
        StringBuilder builder = new StringBuilder("");
        StringBuilder s = new StringBuilder("ddfffffffffffffssan");

        String test = "test";
        String t = "t";
        System.out.println(
            t.charAt(0)
        );



        s.append(" ");
        System.out.println(s.indexOf(" "));
        System.out.println(s);
        System.out.println(s.length());
        s.append('J');
        System.out.println(s.delete(0, 7));
        System.out.println(s.length());


        System.out.println((int)'1');
        //srs.s    //x.chang
       // System.out.println(srs);
        // for(int i=0; i<26; i++){
        //    // char x = (char)('a'+i);
        //     builder=(builder.append(x));
        //     System.out.print(x +" ");
        // }

        
        // System.out.println(Arrays.toString((builder.toString()).toCharArray()));

        // for(int i=0; i<26; i++){
        //     char x = (char)('A'+i);
        //     System.out.print(x +" ");
        // }
    }
}
