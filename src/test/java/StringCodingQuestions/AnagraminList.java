package StringCodingQuestions;

import java.util.ArrayList;
import java.util.Arrays;

public class AnagraminList {

	public static void main(String[] args) {
		
		
		String arr[] = {"run", "race", "nur", "cera"};

        ArrayList<String> newobj = new ArrayList<>();// new array list 

        for (int i = 0; i < arr.length; i++) {
            String al = arr[i]; //run

            // Convert the string to a char array and sort it
            char[] a = al.toCharArray();
            Arrays.sort(a); //nru

            for (int j = i + 1; j < arr.length; j++) {
                String a2 = arr[j]; //race

                // Convert the second string to a char array and sort it
                char[] b = a2.toCharArray(); //
                Arrays.sort(b); //acer

                // Compare the sorted char arrays to check i
                //f they are anagrams
                if (Arrays.equals(a, b)) {
                    // Convert char arrays back to strings and add them to the list
                    newobj.add(al);
                    newobj.add(a2);
                }
            }
        }

        System.out.println(newobj);
    }
}