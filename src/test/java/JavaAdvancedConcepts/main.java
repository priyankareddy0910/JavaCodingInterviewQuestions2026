package JavaAdvancedConcepts;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Browse newobj =  new Browse();
		
		Browse newobj = Browse.getInstance();	 // onject wil be created 
		

		
		Browse newobj1 = Browse.getInstance(); //same object will be shared 
		
		Browse.getInstance().displaymsg();
		
		

	}

}
