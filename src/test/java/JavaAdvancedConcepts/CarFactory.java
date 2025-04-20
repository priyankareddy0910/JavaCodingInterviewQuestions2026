package JavaAdvancedConcepts;

public class CarFactory {
	
	public Car  getCar(String CarType) {
		
		if(CarType==null) {
			
			return null;
			
		}if(CarType.equalsIgnoreCase("Suv")) {
			
			return new Suv();
		}else if (CarType.equalsIgnoreCase("Sedan")) {
			return new Sedan();
			
		}
		
		return null;
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		

	}

}
