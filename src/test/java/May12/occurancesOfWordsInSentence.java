package May12;

import java.util.HashMap;
import java.util.Map;

public class occurancesOfWordsInSentence {

    public static void main(String[] args) {
        String str = "i am am indian indain indain";
        Map<String,Integer> wordsOccurances = new HashMap<>();

        for(String word : str.split(" ")){
            wordsOccurances.put(word,wordsOccurances.getOrDefault(word,0)+1);
        }

        System.out.println(wordsOccurances);


    }
}
