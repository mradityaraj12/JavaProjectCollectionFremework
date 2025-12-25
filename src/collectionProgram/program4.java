package collectionProgram;

import java.util.Collection;
import java.util.TreeSet;
public class program4 {
	public static void main(String[] args) {
		Collection<Integer> c1 = new TreeSet<>();
		c1.add(10);
		c1.add(15);
		c1.add(20);
		c1.add(35);
		c1.add(40);
		c1.add(5);
		c1.add(40);
		System.out.println(c1);
		System.out.println(c1.size());
		System.out.println(c1.contains(45));
	}

}
