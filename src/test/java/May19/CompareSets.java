package May19;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CompareSets {
    public static void main(String[] args) {
        Set<String> set1 =
                new HashSet<>(Arrays.asList("apple", "banana", "orange"));
        Set<String> set2 =
                new HashSet<>(Arrays.asList("orange", "banana", "apple"));

        boolean areEqual = set1.equals(set2);
        System.out.println("Sets are equal: " + areEqual);
    }
}
