package ArraysCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ArrayListofStringBuubleSort {

	public static void main(String[] args) {
		 ArrayList<String> newobj = new ArrayList<>();
	        
		 //ArrayList<String> newobj = new ArrayList<>();
	        
	        newobj.add("bananna");
	        newobj.add("apple");
	        newobj.add("cherry");

	        // Bubble Sort Logic
	        for (int i = 0; i < newobj.size() - 1; i++) {
	            for (int j = 0; j < newobj.size()-1-i; j++) {
	                if (newobj.get(j).compareTo(newobj.get(j + 1)) > 0) {
	                    // Swap adjacent elements if they are in the wrong order
	                    String temp = newobj.get(j);
	                    newobj.set(j, newobj.get(j + 1));
	                    newobj.set(j + 1, temp);
	                }
	            }
	        }

	        System.out.println(newobj);
	    }
	}