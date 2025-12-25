package RunLoop;

import java.util.*;

public class program7 {
	public static void main(String[] args) {
		List<Integer> l1=new ArrayList<>();
		l1.add(12);l1.add(34);l1.add(33);
		l1.add(47);l1.add(46);l1.add(50);
		l1.add(39);l1.add(38);l1.add(24);
		Iterator<Integer> itr=l1.iterator();
		while(itr.hasNext()) {
			int n=itr.next();
			if (n % 2 == 1) {
				itr.remove(); // Using iterator's remove method to avoid ConcurrentModificationException
			}
		}
		System.out.println(l1); // Print the modified list
	}

}
