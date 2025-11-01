package LinkedList.Doubly;

public class DoublyLL {
    public static class Node{
        int val;
        Node next;
        Node prev;
        Node(int x){
            val=x;
        }
    }
    public static class DoublyList{
        Node head;
        Node tail;
        DoublyList(Node x){
            head = x;
        }

        void insertAt(int n, int xx){
            Node x = new Node(xx);
            if(n==0){
                x.next = head;
                head.prev =  x;
                head = x;
                
                return;
            }
            Node temp = head;
            while(n>1){
                temp = temp.next;
                n--;
            }
            x.next = temp.next;
            temp.next = x;
            x.prev = temp;
            x.next.prev = x;
        }
        void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
        }
        void displayRev(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.val + " ");
                temp = temp.next;
            }

    }

    public static void main(String[] args) {
        Node x = new Node(10);
        Node a = new Node(12);
        a.prev = x;
        x.next = a;
        Node b = new Node(14);
        a.next = b;
        Node c = new Node(17);
        b.next = c;
        DoublyList L = new DoublyList(x);
        L.display();
        //Node w = new Node(797);
        L.insertAt(0,898);
        System.out.println();
        L.display();


    }
}
}   