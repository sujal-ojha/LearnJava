package Strings;

public class LeetCodeString {
    
    public static int strStr(String haystack, String needle) {
       
        int j=0;
        int i=0;
        int next=0;
 
        while(i<haystack.length()){

            char ch = haystack.charAt(i);
            char c = needle.charAt(j);
            
            if(j==needle.length()-1 && c==ch ) return i-j; 

            if(haystack.charAt(i)==needle.charAt(0) && j!=0) next = i;//4
           

            if(c==ch){
                j++;
                i++;
            }
            else{
                j=0;
                i=next;
            }

            
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(strStr("mississippi", "issip"));
    }
}
