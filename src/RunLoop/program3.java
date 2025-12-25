package RunLoop;

import java.util.ArrayList;
import java.util.List;

public class program3 {
	public static void main(String[] args) {
		List<Integer> l1=new ArrayList<>();
		l1.add(12);l1.add(34);
		l1.add(33);l1.add(46);
		l1.add(39);l1.add(38);
		l1.add(24);
		
		// Remove Odd Element for loop
		for(int i=0;i<l1.size();i++) {
			if(l1.get(i) % 2 == 1) {
				l1.remove(i);
				i--;
			}
			
		}
		
		System.out.println(l1);
	}

}
