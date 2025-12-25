package Set_Program;

import java.util.LinkedHashSet;
import java.util.Set;

public class program2 {
	public static void main(String[] args) {
		Set<Integer> s1=new LinkedHashSet<>();
		s1.add(12);s1.add(null);
		s1.add(64);s1.add(17);
		s1.add(81);s1.add(100);
		s1.add(17);s1.add(100);
		System.out.println(s1);
	}

}
