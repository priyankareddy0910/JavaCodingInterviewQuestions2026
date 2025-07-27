package May12;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class printFirstDuplicateUsingLinkedhashmap {
    public static void main(String[] args) {
        String inputString = "mooohhhaaaan";
        Map<Character,Integer> characterCount = new LinkedHashMap<>();
        //  <'m',1> <'o',3> <h,1>
        for(char c: inputString.toCharArray()){  //{'m','o','o',
            characterCount.put(c,characterCount.getOrDefault(c,0)+1);
        }
        //print second duplicate
        int counter =0;
        for(   Map.Entry<Character,Integer> entry:characterCount.entrySet()){
            if(entry.getValue()>1){
                counter= counter+1;
            }
            if(counter==1){
                System.out.println("Second duplicate Character is "+entry.getKey());
                break;
            }
        }
    }
}
