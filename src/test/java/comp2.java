import java.util.Comparator;

public class comp2 implements Comparator<ComparatorCoding2> {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	@Override
	public int compare(ComparatorCoding2 o1, ComparatorCoding2 o2) {
		// TODO Auto-generated method stub
		return o1.getCollegename().compareTo(o2.getCollegename());
		
		
	}

}


