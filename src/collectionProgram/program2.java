package collectionProgram;

import java.util.ArrayList;

public class program2 {
	public static void main(String[] args) {
		ArrayList<Integer> a1 = new ArrayList<>();
		
		a1.add(10);   a1.add(20);  a1.add(22);
		a1.add(12);   a1.add(25);   a1.add(32);
		
		System.out.println(a1.get(0));
		System.out.println(a1.get(0) +100);
	}

}
