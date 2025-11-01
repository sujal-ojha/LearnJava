public class Problem33 {
    public static void main(String[] args) {

        String[] bound1 = {"9:00", "20:00"};
        String[][] person1 = {{"12:00", "13:00"},{ "16:00", "18:00"} ,{ "9:00", "10:30"}};


        String[][] person2 = {{"12:00", "13:00"},{ "16:00", "18:00"} ,{ "9:00", "10:30"}};
        String[] bound2 = {"10:00", "18:30"};

        if (convert(bound1[0]) < convert(person1[0][0])) {
	    //addTimeSlotToArray(bound1[0], person1[0][0]);
        }

        if (convert(bound2[0]) < convert(person2[0][0])) {
        	//addTimeSlotToArray(bound2[0], person2[0][0])
        }

        for(int i=0; i<person1.length-1; i++){
         	//addTimeSlot to array(person1[i][1],person1[i+1][0])
        }   

        for(int i=0; i<person2.length-1; i++){
         	//addTimeSlot to array(person2[i][1],person2[i+1][0])
        }


        if (convert(bound1[1])>convert(person1[person1.length-1][1])) {
            	//addTimeSlotToArray()  
        }   
        if (convert(bound2[1])>convert(person2[person2.length-1][1])){
        	//addTimeSlot to array(person[i][1],person[i+1][0])
        }

    

    }


    public static int convert(String time){
        int n = 1;
        int hr = 0 ;
        int min = 0 ;
        for(int i=0; i<2; i++){
            char ch = time.charAt(i);
            if(ch==':'){
                break;
            }
            hr=(hr*10)+(int)(ch-48);
        }

        for(int i=time.length()-2; i<time.length(); i++){
            char ch = time.charAt(i);
            min=(min*10)+(int)(ch-48);
        }
        n = (hr*60)+min;
        
        return n;
    }
}
/*['12:00', '13:00'], ['16:00', '18:00']] ['9:00', '10:30'],
['9:00', '20:00]
['10:00', '11:30'], ['12:30', '14:30'], ['14:30', '15:00'], ['16:00', '17:00']
['10:00', '18:30']
30 */