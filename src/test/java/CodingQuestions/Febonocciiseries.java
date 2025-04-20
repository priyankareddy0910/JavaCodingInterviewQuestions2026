package CodingQuestions;

public class Febonocciiseries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n1=0; int n2=1; int sum=0;
		
		System.out.println(n1+" "+n2);

		
		for(int i=1;i<6;i++) {
		
			sum=n1+n2; // 0=0+1;
			
			n1=n2;
			
			n2=sum;
			
			
			System.out.println(sum);	
			
			
		}
	}

}
