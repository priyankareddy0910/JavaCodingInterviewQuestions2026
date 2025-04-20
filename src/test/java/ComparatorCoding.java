import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ComparatorCoding {


		 public static void main(String[] args) {
		        ArrayList<Integer> newobj = new ArrayList<>();

		        newobj.add(51);
		        newobj.add(18);
		        newobj.add(33);//18,33,51 //51,33,18
		        
		        
		        Comparator<Integer> com = new comp();

		        //Collections.sort(newobj);
		        
		        Collections.sort(newobj, com);
		        
		       // Collections.sort(null, null);
		        
		        
		        for(Integer k:newobj) {
		        	
		        	System.out.println(k);
		        	
		        }

		       
	}

}
