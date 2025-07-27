package May12;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class printingUniqueNumbers {

    public static void main(String[] args) {
        int[] arr = {1,1,5,6,7,2,3,4,4};
        //2,3,5,6,7
        Map<Integer,Integer> numberOccurances = new HashMap<>();
        for(int num : arr){
            numberOccurances.put(num,numberOccurances.getOrDefault(num,0)+1);
        }
        //  <1,2> <5,1> <6,1> <7,1><2,1><4,2>
        for(   Map.Entry<Integer,Integer> entry:numberOccurances.entrySet()){
            if(entry.getValue() ==1){
                System.out.println(entry.getKey());
            }
        }
    }
}
