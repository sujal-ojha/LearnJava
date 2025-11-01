package StackQ;

import java.util.Stack;

public class QueueUsingStack {

    public static class InnerQueueUsingStack {
        Stack<String> s = new Stack<>();
        Stack<String> ss = new Stack<>();
        void add(String x){
            s.push(x);
        }
        String remove(){
            while(!s.isEmpty()){
                ss.push(s.pop());
            }
            String removed = ss.pop();

            while(!ss.isEmpty()){
                s.push(ss.pop());
            }
            return removed;
        }

        Stack print(){
            return s;
        }
        
        String peek(){
           return s.peek(); 
        }
 

    }


    public static void main(String[] args) {
        InnerQueueUsingStack queue = new InnerQueueUsingStack();
        queue.add("A");
        queue.add("B");
        queue.add("C");
        

        // Display the queue
        System.out.println("Queue: " + queue.print()); // Output: [A, B, C]

        // Remove and return the head
        System.out.println("Removed: " + queue.remove()); // Output: A

        // Peek at the front without removing
        System.out.println("Front: " + queue.peek()); // Output: B

        // Queue after removal
        System.out.println("Updated Queue: " + queue.print()); // Output: [B, C]

    }
}
