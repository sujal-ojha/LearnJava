package Queue;

public class queueImplementation {

    public static class Node{
        int val;
        Node next;
        Node(int val){this.val=val;}
        Node(int val, Node next){
            this.val = val;
            this.next = next;
        }
    }

    public static class QueLL{
        private Node head = null;
        private Node tail = null;
        int size = 0;

        
        void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.val+" ");
                temp=temp.next;

            }
            System.out.println();
        }

        void add(int val){
            Node temp = new Node(val);
            if(size==0){
                tail=temp;
                head=temp;
                size++;
                return;
            }
            tail.next = temp;
            tail = tail.next;
            size++;
        }

        int poll(){
            Node temp = head;
            head = head.next;
            size--;
            return temp.val;
        }

        int peek(){
            return head.val;
        }


    }

    public static void main(String[] args) {
        QueLL list = new QueLL();
        list.add(4);
        list.add(6);
        System.out.println(list.peek());
        list.add(1);
        list.add(3);
        list.add(1);
        list.add(3);
        list.display();
        list.poll();
        list.display();
        
    }
}
