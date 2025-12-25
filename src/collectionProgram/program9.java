package collectionProgram;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class program9 {
	public static void main(String[] args) {
		
		List<Integer> l1 = new ArrayList<>();
		
		l1.add(12);
		l1.add(50);
		l1.add(80);
		l1.add(2);
		l1.add(5);
		l1.add(10);
		l1.add(20);
		l1.add(3);
		l1.add(60);
		
		Collections.sort(l1);
		System.out.println(l1);
		
	}

}
