package May12;

import java.util.HashMap;
import java.util.Map;

public class FIrstDuplicateCharacterInstring {
    public static void main(String[] args) {
        String inputString = "mohaaaan";
        Map<Character,Integer> characterCount = new HashMap<>();
        //  <'m',1> <'o',3> <h,1>
        for(char c: inputString.toCharArray()){  //{'m','o','o',
//            if(characterCount.containsKey(c)){
//                characterCount.put(c,characterCount.get(c)+1);
//                System.out.println("First duplicate character is "+c);
//                break;
//            }else {
//                characterCount.put(c,1);
//            }
            if((characterCount.getOrDefault(c,0))>0){
                System.out.println(c);
                break;
            }
            characterCount.put(c,characterCount.getOrDefault(c,0)+1);
        }
    }
}
