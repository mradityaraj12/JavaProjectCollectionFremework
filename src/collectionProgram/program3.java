package collectionProgram;

import java.util.ArrayList;
import java.util.Collection;

public class program3 {

	public static void main(String[] args) {
	    Collection<Integer> c1 = new ArrayList<>();
	    
	    c1.add(12);
	    c1.add(20);
	    c1.add(25);
	    c1.add(32);
	    c1.add(40);
	    c1.add(48);
	    c1.add(72);
	    c1.add(50);
	    c1.add(45);
	    System.out.println(c1);
	    c1.remove(25);
	    System.out.println(c1);
	}
}
