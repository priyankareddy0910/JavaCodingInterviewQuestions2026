
public class Student implements Comparable<Student>{
	
	
	int rollno;
	
	String name;
	
	int marks;
	
	
	Student(int rollno, String name,int marks){
		
		this.rollno=rollno;
		
		this.name=name;
		
		this.marks=marks;

	}
	
	
	
	

	@Override
	public String toString() {
		return "Comparableadvance [rollno=" + rollno + ", name=" + name + ", marks=" + marks + "]";
	}



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	}



	@Override
	public int compareTo(Student anotherStudent) {
		// TODO Auto-generated method stub
		
			
	 int x=this.rollno;
		
		int y=anotherStudent.rollno;
		
	        //return (x < y) ? -1 : ((x == y) ? 0 : 1);
		
		//return anotherStudent.name.compareTo(this.name);
		
		return(Integer.compare(x, y));
		
	}



}
