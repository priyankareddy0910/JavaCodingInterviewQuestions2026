package May19;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ListToSet {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana", "apple", "orange");

        // Convert List to Set (removes duplicates)
        Set<String> set = new HashSet<>(list);

        System.out.println("Original List: " + list);
        System.out.println("Converted Set: " + set);
    }

}
