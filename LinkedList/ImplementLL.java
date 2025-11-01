package LinkedList;


public class ImplementLL {

    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static class Linkedlist{
        Node head = null;
        Node tail = null;
        int size = 0;
        public int data;

        void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
        }
        void displayRev(Node h){
            if(h.next==null) return;
            displayRev(h.next);
            h.next.next = h;
        }
        // int size(){
        //     int count = 0;
        //     Node temp = head;
        //     while(temp!=null){
        //         count++;
        //         temp = temp.next;
        //     }
        //     return count;
        // }

        void deleleNthEnd(int n){
            if(n>size || n==0){
                System.out.println("invalid index");
                return;
            }            
            else{
                Node slow = head;
                Node fast = head;
                for(int i=0; i<n; i++){
                    fast=fast.next;
                }
                if(fast==null){
                    head=head.next;
                    return;
                }
                while(fast.next != null){
                    slow = slow.next;
                    fast = fast.next;
                }
                slow.next=slow.next.next;

            }
        }

        public void insertAtEnd(int a){
            Node temp = new Node(a);
            if(tail==null){
                tail = temp;
                head = tail;
            }
            else{
                tail.next = temp;
                tail = temp;
            }
            size++;
        }

        void insertAtHead(int a){
            Node temp = new Node(a);
            if(head!=null){
                temp.next = head;
            }
            head = temp;
            size++;
        }

        void insertAt(int idx, int data){
            if(idx==size){
                insertAtEnd(data);
                return;
            }
            else if(idx==0){
                insertAtHead(data);
                return;
            }
            else if(idx>size || idx<0){
                System.out.println("Index is not available");
                return;
            }
            Node temp = head;
            Node toAdd = new Node(data);
            while(idx>1){
                temp = temp.next;
                idx--;
            }
            toAdd.next = temp.next;
            temp.next = toAdd;
            size++;
        }

        int get(int idx){
            if(idx>size || idx<0){
                System.out.println("Index is not available");
                return -1;
            }
            Node temp = head;
            for(int i=1; i<idx+1; i++){
                 temp = temp.next;
            }
            return temp.data;
        }

        void set(int idx, int data){
            if(idx>size || idx<0){
                System.out.println("Index is not available");
                return ;
            }
            Node temp = head;
            for(int i=1; i<idx+1; i++){
                 temp = temp.next;
            }
            temp.data = data;
        }

        void deleteAt(int idx){
            Node temp = head;
            if(idx>size || idx<0){
                System.out.println("Index is not available");
                size--;
                return ;
            }
            else if(idx==0){
                head = head.next;
                return;
            }
            for(int i=1; i<idx-1; i++){
                temp = temp.next;
            }
            if(temp.next.next==null){
                temp.next = null;
                tail = temp;

            }
            else{
                temp.next = temp.next.next;
            }
            size--;
        }

    }

    public static void main(String[] args) {
        Linkedlist ll = new Linkedlist();
        ll.insertAtEnd(6);
        ll.insertAtEnd(6);
        ll.insertAtHead(6);
        ll.insertAtHead(6);
        ll.display();
        System.out.println("\nsize : " + ll.size);
        ll.insertAt(1, 87);
        ll.display();
        System.out.println("\nsize : " + ll.size);
        System.out.println(ll.get(2));
        ll.set(1, 967);
        ll.display();
        //ll.deleteAt(0);
        System.out.println();
        ll.display();
        System.out.println();
        //ll.deleleNthEnd(3);      
        ll.display();
        // System.out.println(ll.head.data);
        // System.out.println(ll.tail.data);
        // System.out.println(ll.head.data==ll.tail.data);
        // System.out.println(ll.get(0)==ll.get(1));
        // System.out.println(ll.head.equals(ll.tail));
        // String[] x,x1,x2;
        // x = new String[5];
        // x1 = new String[2];
        // x2 = new String[3];
        // x1[0]="dhhh";
        // x2[0]="dhhh";
        // String []xx = x.clone();
        // x[0]=x1[0]+x2[0];
        // System.out.println(x[0]);
        // x2 = x.clone();
        // System.out.println(Arrays.toString(x2));
        System.out.println();
        ll.displayRev(ll.head);
        ll.display();
    }
}
