package StackQ;

public class StackUsingLL {
    public static class Node{
        int data ;
        Node next;
        Node(){}
        Node(int d){
            this.data = d;
        }
    }
    public static class StackUsinLL{
        
        Node head = new Node();
        int size=0;

        int size(){
            return size;
        }

        void push(int x){
            Node temp = new Node(x);
            temp.next = head;
            head = temp;
            size++;
        }

        int pop(){
            int temp = head.data;
            head=head.next;
            size--;
            return temp;
        }

        int peek(){
            return head.data;
        }

        void display(){
            if(size==0){
                System.out.print("Stack is empty");
                return;
            }
            Node temp = head;
            System.out.print("[");
            for(int i=0; i<size-1; i++){
                System.out.print(temp.data + ", ");
                temp = temp.next;
            }
            System.out.print(temp.data+"]");
        }


    }
    public static void main(String[] args) {
        StackUsinLL st = new StackUsinLL();
        st.push(5);
        st.push(8);
        st.display();

    }
}
