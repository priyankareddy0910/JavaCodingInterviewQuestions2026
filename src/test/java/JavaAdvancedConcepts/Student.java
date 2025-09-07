//
//package JavaAdvancedConcepts;
//
//import java.util.ArrayList;
//import java.util.Collections;
//
//public class Student implements Comparable {
//	
//	int rollno;
//    String name, address;
//    
//    Student(int rollno,String name, String address){
//    	this.rollno=rollno;
//    	this.name=name;
//    	this.address=address;
//    }
//    
//    public String tostring() {
//    	
//    	 return this.rollno + " " + this.name + " "
//    	            + this.address;
//    }
//   
//
//	public int compareTo(Student o) {
//		// TODO Auto-generated method stub
//		return this.rollno-o.rollno;
//	}
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		
//		
//		ArrayList<Student> ar = new ArrayList();
//		
//		  ar.add(new Student(111, "Mayank", "london"));
//	        ar.add(new Student(131, "Anshul", "nyc"));
//	        ar.add(new Student(121, "Solanki", "jaipur"));
//	        ar.add(new Student(101, "Aggarwal", "Hongkong"));
//		
//	        Collections.sort(ar, new Sortbyroll());
//	        
//	        // Display message on console for better readability
//	        System.out.println("\nSorted by rollno");
//	 
//	        // Again iterating over entries to print them
//	        for (int i = 0; i < ar.size(); i++)
//	            System.out.println(ar.get(i));
//	        
//	
//	      }
//
//	@Override
//	public int compareTo(Object o) {
//		// TODO Auto-generated method stub
//		return 0;
//	}
//	
//	// here we have to compare -- 
//
//
//
//
//	
//
//}
//
