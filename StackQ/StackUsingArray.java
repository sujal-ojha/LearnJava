package StackQ;

public class StackUsingArray {

    public static class Stackk{
        int[] arr = new int[10];
        int size = 0;

        void display(){
            System.out.print("[");
            if(size==0){
                System.out.println("Stack is Empty");
            }
            for(int i=0; i<size-1; i++){
                System.out.print(arr[i] + ", ");
            }
            System.out.printf("%d] \n",arr[size-1]);
        }

        void push(int x){
            if(size==arr.length){
                int [] temp = new int[2*arr.length];
                for(int i=0; i<arr.length; i++){
                    temp[i]=arr[i];
                }
                arr=temp;
            }
            arr[size] = x;
            size++;
        }

        int peek(){
            if(size==0){
                System.out.println("Stack in Empty");
                return -1;
            }
            return arr[size];
        }

        int size(){
            return size+1;
        }

        int pop(){
            if(size==0){
                return -1;
            }
            int temp = arr[size];
            arr[size] = 0;
            size--;
            return temp;
        }

        int capacity(){
            return arr.length;
        }
    }
    public static void main(String[] args) {
        Stackk st = new Stackk();
        st.push(4);
        st.display();
        st.push(8);
        st.push(43);
        st.display();
        for(int i=0; i<=7; i++){
            st.push(i);
        }
        st.display();

    }
}
