package RunLoop;

import java.util.ArrayList;
import java.util.List;

public class program2 {
	public static void main(String[] args) {
		List<Integer> l1=new ArrayList<>();
		l1.add(12);l1.add(34);
		l1.add(33);l1.add(46);
		l1.add(39);l1.add(38);
		l1.add(24);
		
		//forEach  loop
		for(int x : l1) {
			System.out.println(x);
		}
	}

}
