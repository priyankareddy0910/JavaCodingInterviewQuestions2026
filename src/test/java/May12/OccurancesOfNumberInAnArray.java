package May12;

import java.util.HashMap;
import java.util.Map;

public class OccurancesOfNumberInAnArray {

    public static void main(String[] args) {
        int[] arr = {1,1,5,6,7,2,3,4,4};
        //2,3,5,6,7
        Map<Integer,Integer> occurancesOfNumbers = new HashMap<>();
        for( int i : arr){
            occurancesOfNumbers.put(i,occurancesOfNumbers.getOrDefault(i,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry :occurancesOfNumbers.entrySet()){
            System.out.println( "["+ entry.getKey()+ "-"+ entry.getValue()+ "]");
        }

    }

}
