package LeetCode;

class problem2 {
    public static void main(String[] args) {
        System.out.println(isAnagram("anagram","nagaram"));
    }
    
    public static boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;

        StringBuilder sbt = new StringBuilder(t);
        StringBuilder sbs = new StringBuilder(s);

        for(int i=0; i<sbs.length(); i++){
            char cht = sbt.charAt(0);
            char chs = sbs.charAt(i);
            if(cht==chs){
                sbt.deleteCharAt(0);
                sbs.deleteCharAt(i);
                i=-1;
            }
        }
        if(sbt.length()==1) return true;

        return false;
    }
}