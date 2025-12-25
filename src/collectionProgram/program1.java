package collectionProgram;

import java.util.ArrayList;

public class program1 {
	public static void main(String[] args) {
		ArrayList a1 = new ArrayList();
		
		System.out.println(a1);
		a1.add(10);
		a1.add(20);
		a1.add(15.2);
		a1.add(25);
		a1.add('A');
		a1.add("Aditya");
		
		System.out.println(a1);
		System.out.println(a1.get(2)); 
		System.out.println((Integer)a1.get(2) + 20);
		System.out.println("=============================");
		Object o1 = a1.get(0);
		System.out.println((Integer)a1.get(0)+100);
		
		System.out.println("=============================");
		
		Integer t1 =(Integer)a1.get(3);
		System.out.println(t1+100);
		System.out.println("=============================");
		Double d= (double)a1.get(2);
		System.out.println(d+100);
		
		
		
		
	}

}
