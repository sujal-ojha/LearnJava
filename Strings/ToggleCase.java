package Strings;

public class ToggleCase {
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder();
        str.append("Sujal");
        
        System.out.println((int)('a'));

        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if((int)ch>90){
                str.setCharAt(i,(char)(ch-32));
            }
            else{
                str.setCharAt(i,(char)(ch+32));
            }
        }
        System.out.println(str);
    }
}
