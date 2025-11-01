package StackQ;
import java.util.Stack;

public class Stackmp {
    
    public static void displayStack(Stack<Integer> st){
        Stack<Integer> gt = new Stack<>();
        int n = st.size();
        for(int i=0; i<n; i++){
            int x = st.pop();
            System.out.print(x + " ");
            gt.push(x);
        }
        while(gt.size()>0){
            st.push(gt.pop());
        }
    }
    public static void reverseRecur(Stack<Integer> st) {
        if(st.size()<=0) return;
        int x = st.pop();
        reverseRecur(st);
        st.push(x);
        
        
        
    }
    public static void displayRecur(Stack<Integer> st){
        if(st.size()<=0) return;
        int x = st.pop();
        
        displayRecur(st);
        System.out.print(x + " ");
        st.push(x);

    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(0);
        st.push(1);
        st.push(7);
        System.out.println(st.contains(0));
        System.out.println(st);
        displayStack(st);
        System.out.println();
        displayRecur(st);
    }
}
