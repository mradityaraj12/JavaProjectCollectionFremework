package Set_Program;

import java.util.HashSet;
import java.util.Set;

public class Program1 {
	public static void main(String[] args) {
		
		Set<Integer> s1 =new HashSet<>();
		
		s1.add(12);s1.add(49);s1.add(64);s1.add(17);
		s1.add(null);s1.add(100);
		s1.add(17);s1.add(100);
		s1.add(2);
		System.out.println(s1);
		
		Integer x = 34;
		System.out.println(x.hashCode());
		
		String s = "ABc";
		System.out.println(s.hashCode());
		System.out.println(s.charAt(2));
		System.out.println(s.codePointAt(1));
		
		
	}
	

}
