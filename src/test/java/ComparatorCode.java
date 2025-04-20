import java.util.ArrayList;
import java.util.Collections;

import java.util.ArrayList;
import java.util.Collections;

public class ComparatorCode implements Comparable<ComparatorCode> {
    private String name;
    private int age;
    
    //one way sorting based on the age or bases on the Name you can sort

    ComparatorCode(int age, String name) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public int compareTo(ComparatorCode o) {
    	
    	return Integer.compare(this.age, o.age);
    }
    
    @Override
    public String toString() {
        //return "Name: " + name + ", Age: " + age;
        
        return "Name :" +name + ", Age: " +age;
    }
    
    

    public static void main(String[] args) {
        ArrayList<ComparatorCode> newobj = new ArrayList<>();		

        newobj.add(new ComparatorCode(15, "Priyanka"));
        newobj.add(new ComparatorCode(500, "Apple"));

        Collections.sort(newobj);

        for (ComparatorCode k : newobj) {
            System.out.println(k);
        }
    }
}