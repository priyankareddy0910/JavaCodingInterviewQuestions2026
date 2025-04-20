package JavaAdvancedConcepts;

public class CarTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		CarFactory newobj = new CarFactory();
		
		Car hey =newobj.getCar("Suv");
		
hey.assemble();
	}

}
