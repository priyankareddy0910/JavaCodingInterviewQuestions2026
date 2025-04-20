package JavaAdvancedConcepts;

public class Browse{
	
	private static Browse INSTANCE; //null 
	
	//private 
	
	//define private cons	
	private Browse(){
		
	}

	//create a method it should return object 	
	public static Browse getInstance() {
				
		if(INSTANCE==null) {
			
			
			 INSTANCE = new Browse();//object creation
		}
		return INSTANCE;
		
		
	}	
	
		public void displaymsg() {
			
			System.out.println("browser info");						
		}
			
}	
						