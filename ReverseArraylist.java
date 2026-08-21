import java.util.ArrayList;
public class ReverseArraylist {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(5);
        list.add(9);
        list.add(6);
        list.add(8);


        // //Reverse print      O(n) linear time
        // for(int i=list.size()-1; i>=0; i--) {
        //     System.out.println(list.get(i) + " ");
        // }
        // System.out.println();

       
        //Find Maximum
        int max = Integer.MIN_VALUE;
        for(int i=0; i<list.size(); i++) {
            // if(max < list.get(i)) {
            //     max = list.get(i);
            // }
            max = Math.max(max, list.get(i));
        }

        System.out.println("max element = " + max);
    }
}
