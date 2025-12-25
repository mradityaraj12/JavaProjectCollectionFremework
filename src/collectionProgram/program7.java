package collectionProgram;
import java.util.*;
public class program7 {
	public static void main(String[] args) {
		List<Integer> l1 = new ArrayList<>();
		l1.add(12);
		l1.add(15);
		l1.add(50);
		l1.add(30);
		System.out.println(l1);
		l1.remove(1);
		System.out.println(l1);
		
		// Object x = 20;
		
		l1.remove((Object) 30);
		System.out.println(l1);
		
	}

}
