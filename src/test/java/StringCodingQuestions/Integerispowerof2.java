package StringCodingQuestions;

public class Integerispowerof2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=8;
		
		if(n<=0) {
			
			System.out.println("it is not a power of 2");
			
		}else {
			
			for(;n%2==0;n=n/2) {
			
			}
			
			if(n==1) {
				
				System.out.println("it is power of 2");
				
				
			}else {
				
				System.out.println("it is not power of 2");
			}
			
			
		}

	}

}
