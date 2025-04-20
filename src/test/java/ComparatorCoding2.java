import java.util.ArrayList;
import java.util.Collections;

public class ComparatorCoding2 {

        private String Collegename;
        private int Collegeage;
        
        //one way sorting based on the age or bases on the Name you can sort

      
        
        ComparatorCoding2(int Collegeage,String Collegename){//create a constructor assign the value on this
        	
        	this.Collegeage = Collegeage;
        	this.Collegename = Collegename;
        	
        	
        }
        

        public String getCollegename() {
			return Collegename;
		}


	
		public int getCollegeage() {
			return Collegeage;
		}

		 @Override
		    public String toString() {
		        //return "Name: " + name + ", Age: " + age;
		        
		        return "Name :" +Collegename + ", Age: " +Collegeage;
		        
		       
		    }
		    


			public static void main(String[] args) {
		        ArrayList<ComparatorCoding2> newobj1 = new ArrayList<>();

		        newobj1.add(new ComparatorCoding2(50, "Priyanka"));
		        newobj1.add(new ComparatorCoding2(10, "Apple"));

		      Collections.sort(newobj1, new comp2());

		        for (ComparatorCoding2 k : newobj1) {
		            System.out.println(k);
		        }
		    }
		}

