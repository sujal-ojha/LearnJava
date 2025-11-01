package LinkedList;

import java.util.ArrayList;

public class ReverseAL {
    public static ArrayList<Integer> reverseAL(ArrayList<Integer> list){
        int i=0;
        int j=list.size()-1;
        while(i<j){
            int temp = list.get(i);
            list.set(i, list.get(j));
            list.set(j, temp);
            i++;
            j--;
        }
        return list;
    }
    
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(4);
        list.add(6);
        list.add(8);
        list.add(1);
        list.add(0);
        
        System.out.println(list.size()); // prints size
        System.out.println(list.get(2)); //prints i index value
        System.out.println(Integer.valueOf(6)); //gives presence 
        System.out.println(list);
        reverseAL(list);
        System.out.println(list);
    }
}
