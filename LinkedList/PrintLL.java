package LinkedList;

public class PrintLL {
    public static void printLL(Node head) {
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }

    public static void displayLL(Node head) {
        if(head==null) return;
        System.out.print(head.data + " ");
        displayLL(head.next);
    }


    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(4);
        Node b = new Node(5);
        Node c = new Node(9);
        Node d = new Node(3);
        a.next = b;
        b.next = c;
        c.next = d;

    

        Node temp = a;
        for(int i=0; i<4; i++){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }//this is not an efficient way
        
        System.out.println();

        temp = a;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }

        System.out.println();

        printLL(a);

        System.out.println();
        
        displayLL(a);
    }
}
