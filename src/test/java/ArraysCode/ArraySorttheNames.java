package ArraysCode;

import java.util.Arrays;

public class ArraySorttheNames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		String name[]={"BANANA","APPLE","AVAKADO","PINEAPPLE","MANGO","KIWI"};
		int n = name.length; //array length=5

		String tmp;
		for(int i=0; i<name.length-1; i++)
		{
		    for(int j=0; j<name.length-1; j++)  //after every iteration 1 element gets placed
		    {
		        if( name[j].compareTo(name[j+1]) > 0){
		           tmp=name[j];
		           name[j]=name[j+1];
		           name[j+1]=tmp;
		        }
		    }
		}
		System.out.println(Arrays.toString(name));
		
	}
	









	}


