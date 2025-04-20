package StringCodingQuestions;

import javax.swing.plaf.basic.BasicBorders.SplitPaneBorder;

public class HelloWorldWorldHello {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Welcome world";
		
		//Welcome world world welcome
		
		String rev="";
		
		String [] a =s.split(" ");
		
		for(int i=1;i>=0;i--) {
			
			rev=rev+a[i]+" ";
		}
		
		
		System.out.println(rev);
		
	   System.out.println(s+"  "+rev);

	}

}
