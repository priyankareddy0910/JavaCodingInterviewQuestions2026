package ArraysCode;

public interface priyanka {
	
	void m1(); // abstract and public 
	
	void m2();	
	
	default void m3(){
		
		System.out.println("default method");	// I can access by creating a object 
		
	}
	
	
	static void m4() {
	
		System.out.println("static  method");	
	}
	
	
	
	
	
	public static void main(String[] args) {
		System.out.println("main  method");
		
		priyanka.m4();
	
	
}
	
}
