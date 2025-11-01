package LeetCode;

import java.util.LinkedList;
import java.util.Queue;

public class problem1 {
    
    public static class Pair{
        int occur = 0;
        // int idx = -1;
        // Pair(){
        //     occur = 0;
        //     idx = -1;
        // }
    }
    public static int firstUniqChar(String s) {
        Pair arr[] = new Pair[26];

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            int j = (int)(ch-'a');
            arr[j].occur=2;
           // arr[j].idx=i;
        }

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            int j = (int)(ch-'a');
            if(arr[j].occur==1) return 0;
        }
        return -1;
    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        firstUniqChar("leetcode");
    }
}
