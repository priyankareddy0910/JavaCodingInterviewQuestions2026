import java.util.Arrays;

public class comparableadvance2  {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student	 [] student= {
				
				
				new Student(101,"yada",300),
				new Student(105,"priyanka",100),
				new Student(103,"reddy",400),
				
		
		
		};
		
		Arrays.sort(student);
		
		System.out.println(Arrays.toString(student));

	}

}
