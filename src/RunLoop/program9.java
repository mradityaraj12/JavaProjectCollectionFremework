package RunLoop;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class program9 {
	
public static void main(String[] args) {
		
		List<Integer> l1=new ArrayList<>();
		l1.add(12);l1.add(34);l1.add(33);
		l1.add(47);l1.add(46);l1.add(50);
		l1.add(39);l1.add(38);l1.add(24);
		ListIterator<Integer> itr=l1.listIterator(l1.size());
		while (itr.hasPrevious()) {
			System.out.print(itr.previous()+" ");
		}
	}

}
