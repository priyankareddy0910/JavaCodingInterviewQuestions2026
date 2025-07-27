package May12;

import java.util.HashMap;
import java.util.Map;

public class OccurancesOfCharactersInWord {

    public static void main(String[] args) {

        String inputString = "mooohhhaaaan";
        Map<Character,Integer> characterCount = new HashMap<>();
        //  <'m',1> <'o',3> <h,1>
        for(char c: inputString.toCharArray()){  //{'m','o','o',
//            if(characterCount.containsKey(c)){
//                characterCount.put(c,characterCount.get(c)+1);
//            }else {
//                characterCount.put(c,1);
//            }
            //
            characterCount.put(c,characterCount.getOrDefault(c,0)+1);
        }

        System.out.println(characterCount);
    }
}
