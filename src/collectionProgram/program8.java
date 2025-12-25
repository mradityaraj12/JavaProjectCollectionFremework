package collectionProgram;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class program8 {
	public static void main(String[] args) {
		 
		String s1 ;
		
		List<Integer> l1 = new ArrayList<> ();
		
		l1.add(12);l1.add(23);
		l1.add(40);l1.add(50);
		l1.add(60);
		System.out.println(l1);
		
		l1.set(1, 120);
		System.out.println(l1);
		
		Collections.sort(l1);
		System.out.println(l1);
		
		
	}

}
