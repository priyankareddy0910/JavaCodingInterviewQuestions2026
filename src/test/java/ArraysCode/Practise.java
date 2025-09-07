package ArraysCode;

import org.apache.http.impl.client.SystemDefaultCredentialsProvider;
import org.openqa.selenium.support.PageFactory;

public  class Practise  {
	
	static int s;
	
	{
		
		int j=10;
		System.out.println("instance blocks");
	}
	static {
		
		s=10;
		int k=10;
		m2();
		System.out.println("configurations set up");
		System.out.println(k);
	}

	Practise(int a){
		
		System.out.println("parm cons");		
	}
	
	void m1() {

		System.out.println("instance method");
	}
	
	static void m2() {
		
		System.out.println("static method");
		
	}
	
	Practise(){
		
		System.out.println("cons");
	}
	

public static void main(String[] args) {
	    	
	Practise newobj = new Practise();
	
	newobj.m1();
	
	Practise.m2();
	
	
	    
	    	
	    	
	    	

	    	//Practise newobj1 = new Practise(10,20);
	    	
	    	
	    	
	    

	    	
	    	
	    
	    	
	    	
	    	
	    	
	    	
	    	

	    	
	    	
	    	
	    	
	    }
	}
	 
	  
	
	 
	  
	  
	
	
	  
	  
	  
	  
	  
	 

		
		
	
		
		
		
	
		
		
	

		
		
		

		
		
		
		
	
	
	
	
	
		



	

	
 
	
		

 