package Array;
import java.util.ArrayList;
import java.util.LinkedList;

public class hardLeetcode {
    
  
  public static class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
  

    public static ListNode reverseKGroup(ListNode head, int k) {
        
        ListNode temp = head;

        ArrayList<ListNode> first = new ArrayList<>();
        ArrayList<ListNode> second = new ArrayList<>();


        int num = k;

        int total = 0;
        int cycle = 1;

        first.add(head);

        while(temp!=null){
            temp = temp.next;
            num--;
            total++;
            if(num==0) {
                num=k;
                cycle++;
                first.add(temp);
            }
        }
        

        ListNode head2 = head;
        int x = k;
        while(x>1){
            head2=head2.next;
            x--;
        }

        temp = head;

        
        ListNode abc = head;

        int w = 0;
        while(total>=k){
            abc = reverse(first.get(w),k);
            second.add(abc);
            total-=k;
            w++;           
        }

        w=0;

        while(w<first.size() && w+1<second.size()){
            first.get(w).next = second.get(w+1);
            w++;
        }
        first.get(w).next = first.get(w+1);
        
        return head2;
    }

    public static ListNode reverse(ListNode abc,int x){
        ListNode prev = null;
        ListNode curr = abc;
        ListNode forw = abc.next;
        int n = x;
        while(curr!=null && n>0){
            forw = curr.next;
            curr.next = prev;

            prev = curr;
            curr = forw;
            if(forw==null) break;
            forw = forw.next;
            n--;
        }
        // n=x;
        // while(n-1>0 && curr!=null){
        //     curr=curr.next;
        //     n--;
        // }
        return prev;
    }

    public static void main(String[] args) {
        ListNode a = new ListNode(1);
        ListNode b = new ListNode(2);
        ListNode c = new ListNode(3);
        ListNode d = new ListNode(4);
        a.next = b;
        b.next = c;
        c.next = d;

        System.out.println();
        ListNode temp = reverseKGroup(a,2);
            while(temp!=null){
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
    }
}
