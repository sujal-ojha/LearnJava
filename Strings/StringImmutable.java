package Strings;

public class StringImmutable {
    public static void main(String[] args) {
        String name = "Sujal";
        System.out.println(name);
        name = "Sujal ojha";
        System.out.println(name);
        name.charAt(0);
        System.out.println(name.length());
        {
            String a = "kunal";
            String b = "kunal";
            //both a and b pointing toward same object which is in pool in heap
            System.out.println(a==b);
            

        }
        
        {
            String a = new String("kunal");
            String b = new String("kunal");
            System.out.println(a==b);//check whether both are pointing to same object
            System.out.println(a.equals(b));//compares values only hence will be TRUE
        


        }

    }
}
