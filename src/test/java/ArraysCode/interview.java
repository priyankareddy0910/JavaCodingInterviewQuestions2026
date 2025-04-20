package ArraysCode;

import java.io.IOException;
import java.util.HashMap;

public class interview {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		String str ="Mountain Climbers";
		
		//Mounta$$n Cl$mbers
		
		StringBuilder newobj = new StringBuilder();
		
		char replacement ='$'; char target='i';  int count =0;
		
		char[] a =str.toCharArray();
		
		for (char c : a) {
            if (c == target) {
                count++;
                
                // Append replacement based on the count of occurrences
                if (count == 1) {
                	newobj.append(replacement).append(replacement);
                } else if (count == 2) {
                    newobj.append(replacement);
                } else {
                    newobj.append(c); // Keep original character if beyond the second occurrence
                }
            } else {
                newobj.append(c); // Append other characters as they are
            }
        }
        
        System.out.println(newobj);
    }
}