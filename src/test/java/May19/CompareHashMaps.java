package May19;

import java.util.HashMap;

public class CompareHashMaps {

    public static void main(String[] args) {
        HashMap<Integer, String> map1 = new HashMap<>();
        map1.put(1, "A");
        map1.put(2, "B");

        HashMap<Integer, String> map2 = new HashMap<>();
        map2.put(2, "B");
        map2.put(1, "A");

        // Compare both keys and values
        boolean isEqual = map1.equals(map2);
        if (isEqual)
        System.out.println("Maps are equal: " + isEqual);
        else
            System.out.println("hashmaps are not equal");
    }
}
