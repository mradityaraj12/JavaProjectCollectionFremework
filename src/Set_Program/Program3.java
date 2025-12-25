package Set_Program;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class Program3 {
public static void main(String[] args) {
		
		
		Set<Integer> s1=new TreeSet<>(Comparator.reverseOrder());
		s1.add(12);s1.add(49);
		s1.add(64);s1.add(17);
		s1.add(81);s1.add(100);
		s1.add(17);s1.add(100);
		System.out.println(s1);
	}


}
