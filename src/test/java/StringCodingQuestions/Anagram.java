package StringCodingQuestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Map.Entry;

import io.cucumber.java.bs.I;

import java.util.Set;
import java.util.TreeSet;

import javax.xml.stream.events.Characters;


public class Anagram {
	
public static  boolean  Anagram(String s1,String s2) {
	
	//tea .// eat
	
	String str1=s1.replaceAll("\\s", "");
	String str2=s1.replaceAll("\\s", "");
	
	if(str1.length()!=str2.length()) {
		
	return false;	
	}else {
		
		char [] a =str1.toLowerCase().toCharArray();
		
	     char [] b =str2.toLowerCase().toCharArray();
	     
	     Arrays.sort(a);
	     Arrays.sort(b);
	     
	     return Arrays.equals(a, b);
		
	}
		

	
	}

	public static void main(String[] args) {
		
		System.out.println(Anagram("eat","tea"));
	
			
		}
		
		
		
	
	}


