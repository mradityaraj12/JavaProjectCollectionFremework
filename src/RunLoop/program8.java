package RunLoop;

import java.util.*;

public class program8 {
	public static void main(String[] args) {
		List<Integer> l1=new ArrayList<>();
		l1.add(12);l1.add(34);l1.add(33);
		l1.add(47);l1.add(46);l1.add(50);
		l1.add(39);l1.add(38);l1.add(24);
		ListIterator<Integer> itr=l1.listIterator();
		while (itr.hasNext()) {
			System.out.print(itr.next()+" ");
		}
		System.out.println("\nIterating in reverse order:");
		while(itr.hasPrevious()) {
			System.out.print(itr.previous()+" ");
		}
	}

}
