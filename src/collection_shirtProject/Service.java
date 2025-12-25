package collection_shirtProject;

import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;

public class Service {
	
	private List<Shirt> shirts = new ArrayList<>();
	private Scanner sc = new Scanner(System.in);
	
	
	public void start() {
		String choice;
		do {
			options();
			System.out.println("Press yes to continue...");
			// sc.nextLine();
			 choice = sc.nextLine();
			
		}while(choice.equalsIgnoreCase("yes"));
		
		System.out.println("Thanku for Program End: ");
	}
	
	
	
	
	public void options() {
		
		System.out.println("Press 1 to add a shirt");
		System.out.println("Press 2 to acess all shirts");
		System.out.println("Press 3 to Acess Shirt By Brand");
	    System.out.println("Press 4 BB $ Size 42");
	    System.out.println("Press 5 Price <= 2500");
	    System.out.println("Press 6 Size 40 & Price >2000");
	    System.out.println("Press 7 Sort Size Low To High");
	    System.out.println("Press 8 Sort Size High to low");
	    System.out.println("perss 9 Sort Price Low to High");
	    System.out.println("press 10 Sort Price High to low");
	    System.out.println("press 11 sort Brand Accendig Order Alpht.");
	    System.out.println("Press 12 Sort Brand Becending Order Alpht.");
	    System.out.println("press 13 Sort PriceLowToHigh ThenSortSizeLowtoHigh");
	    System.out.println("press 14 Sort pricelowToHigh then sortBrandAccendingOrderAlpht..");
	    System.out.println("press 15 Sort pricelowToHigh then sortBrandDecendingOrderAlpht..");
	    System.out.println("press 16 Sort Brand Descending Order then sortSizeHightoLow");
	    System.out.println("Press 17 List All Brand");
	    System.out.println("Press 18 List All Size");
	    System.out.println("Press 19 List All Color");
	    System.out.println("press 20 to Get Count of All Brand");
	    System.out.println("press 21 to Get Count of All Color");
	    System.out.println("press 22 to Get Count of All Size");
		System.out.println("Press 30 to exit");
		int choice =Integer.parseInt(sc.nextLine());
		switch(choice) {
		case 1:
			System.out.println("Enter Shirt Brand:");
			String brand = sc.nextLine();
			System.out.println("Enter Shirt Colre:");
			String color = sc.nextLine();
			System.out.println("Enter Shirt Price:");
			double price = Double.parseDouble(sc.nextLine());
			System.out.println("Enter Shirt Size:");
			int size = Integer.parseInt(sc.nextLine());
			Shirt  newShirt = new Shirt(brand , color , price , size);
			addShirt(newShirt);
			System.out.println("Shirt Added SuccessFully:");
			break;
			
		case 2:
			
			displayAllShirt();
			break;
			
		case 3:
			System.out.println("Enter the Brand:");
//			sc.nextLine();
			String uBrand = sc.nextLine();
			
			acessShirtByBrand(uBrand);
			// sc.nextLine();
			break;
			
		case 4:
			System.out.println("Enter the Brand");
			String usbrand = sc.nextLine();
			System.out.println("Enter the Size");
			int usize = Integer.parseInt(sc.nextLine());
			BlackberrySize42(usbrand , usize);
			break;
			
		case 5:
			PriceLess2500();
			break;
			
		case 6:
			Size40price2000();
			break;
			
		case 7:
			 SortSizeLowtoHigh() ;
			 break;
			 
		case 8:
			SortSizeHightoLow();
			break;
			
		case 9:
			SortPriceLowtoHigh();
			break;
			
		case 10:
			SortPriceHightoLow();
			break;
			
		case 11:
			SortBrandAccendingOrdeAlpht();
			break;
			
		case 12:
			SortBrandDecendingOrderAlpht();
			break;
			
		case 13:
			SortPriceLowToHighThenSortSizeLowtoHigh();
			break;
			
		case 14:
			SortPriceLowToHighThenSortBrandAccendingOrderAlpht();
			break;
			
		case 15 :
			SortPriceLowToHighThenSortBrandDecendingOrderAlpht();
			break;
			
		case 16 :
			SortBrandDescendingOrderAlpatthensortPricehightoLow();
			break;
			
		case 17:
			ListAllBrand();
			break;
			
		case 18:
			ListAllSize();
			break;
			
		case 19:
			ListAllColor();
			break;
			
		case 20 :
			System.out.println("Enter the Brand:");
			
			String ubrand = sc.nextLine();
			int count = getCountonBrand(ubrand);
			System.out.println("Total Shirt count are:" + count);
			
			break;
			
		case 21 :
			System.out.println("Enter the Color is:");
			
			String ucolor = sc.nextLine();
			int Count = getCountonColor(ucolor);
			System.out.println("Total Shirt Color are :" + Count);
			
			break;
			
		case 22 :
			
System.out.println("Enter the Size is:");
			
			int  Usize = Integer.parseInt(sc.nextLine());
			int Counts = getCountonSize(Usize);
			System.out.println("Total Shirt Color are :" + Counts);
			
			break;
			
			
		case 30:
			System.out.println("Exiting...");
			System.exit(0);
			default:
				System.out.println("Invalid choice , please try again.");
			
			
		}
		
	}
	
	
	// All The Methods are in Service Class
	
	// Q 
	
	public void addShirt(Shirt s) {
		shirts.add(s);
		
	}
	
	
	public void displayAllShirt() {
		for(Shirt s : shirts)
			System.out.println(s);
	}
	

	public void acessShirtByBrand(String brand) {
		for(Shirt s : shirts) {
			if(s.brand.equalsIgnoreCase(brand))
				System.out.println(s);
		}
		
	}	
		// c	
		public void BlackberrySize42(String brand , int size) {
			for(Shirt s : shirts)
				if(s.brand.equalsIgnoreCase(brand) && s.size == size)
					System.out.println(s);
		
		
	}
	
		// d
		public void PriceLess2500() {
			for(Shirt s : shirts)
				if(s.price <= 2500)
					System.out.println(s);
			
		}
		
		// e
		public void Size40price2000() {
			for(Shirt s : shirts)
				if(s.size == 40 && s.price > 2000)
					System.out.println(s);
			
		}
		
		
		// f
		public void SortSizeLowtoHigh() {
			Collections.sort(shirts , (a,b) -> a.size - b.size);
			displayAllShirt();
		}
		
		
		// g
		public void SortSizeHightoLow() {
			Collections.sort(shirts ,(a,b) -> b.size - a.size);
			displayAllShirt();
		}
	
		// h
		public void SortPriceLowtoHigh() {
			Collections.sort(shirts ,Comparator.comparingDouble((Shirt s) -> s.price).thenComparing(s -> s.brand));
			System.out.println("Sorting is successfully completred!");
			displayAllShirt();
		}
	
		// i
		public void SortPriceHightoLow() {
			Collections.sort(shirts ,Comparator.comparingDouble((Shirt s) -> s.price).thenComparing(s -> s.brand).reversed());
			System.out.println("Sorting is successfully completred!");
			displayAllShirt();
		}
	
		// j
		public void SortBrandAccendingOrdeAlpht() {
			Collections.sort(shirts , (a,b) -> a.brand.compareToIgnoreCase(b.brand));
			displayAllShirt();
			
		}
		
		// K
		public void SortBrandDecendingOrderAlpht() {
			Collections.sort(shirts,(a,b) -> b.brand.compareToIgnoreCase(a.brand));
			displayAllShirt();
		}
		
		// L
		public void SortPriceLowToHighThenSortSizeLowtoHigh() {
			Collections.sort(shirts , Comparator.comparingDouble((Shirt s) -> s.price).thenComparingInt(s -> s.size));
			System.out.println("Sorting Is Successfully :");
			displayAllShirt();
			
		}	
			
		// M 
		
		public void SortPriceLowToHighThenSortBrandAccendingOrderAlpht() {
			Collections.sort(shirts , Comparator.comparingDouble((Shirt s) -> s.price).thenComparing(s -> s.brand));
			System.out.println("Sorting Is Successfully Assinding Order.. :");
			displayAllShirt();
			
		}	
		
		// N
		
		public void SortPriceLowToHighThenSortBrandDecendingOrderAlpht() {
			Collections.sort(shirts , Comparator.comparingDouble((Shirt s) -> s.price).thenComparing(s -> s.brand).reversed());
			System.out.println("Sorting Is Successfully Decending Order.. :");
			displayAllShirt();
			
		}	
		
		
		// O
	       
		public void SortBrandDescendingOrderAlpatthensortPricehightoLow() {
			Collections.sort(shirts , Comparator.comparing((Shirt s) -> s.brand).thenComparingInt(s -> s.size).reversed());
			System.out.println("Sorting Is Successfully Decending Order brand .. :");
			displayAllShirt();
			
		}	
		
		
		// P
			public void ListAllBrand() {
				Set<String> set = new HashSet<>();
				for(Shirt s : shirts)
					set.add(s.brand);
					System.out.println(set);
			
		}
		
			// Q 
			public void ListAllSize() {
				Set<Integer> set = new HashSet<>();
				for(Shirt s : shirts)
					set.add(s.size);
				System.out.println(set);
			}
			
			// R
			public void ListAllColor() {
				Set<String> set = new HashSet<>();
				for(Shirt s : shirts)
					set.add(s.color);
				System.out.println(set);
			}
			
			// S
			
			public int getCountonBrand(String brand) {
				int count = 0;
				for(Shirt s : shirts) {
					if(s.brand.equalsIgnoreCase(brand))
						count++;
			}
				
			return count;	
				
		}	
			
			
			// T 
			
			public int getCountonColor(String color) {
				int Count = 0;
				for(Shirt s : shirts) {
					if(s.color.equalsIgnoreCase(color))
						Count++;
			}
				
			return Count;	
				
		}	
			
			// U 
			
			public int getCountonSize(int size) {
				int Count = 0;
				for(Shirt s : shirts) {
					if(s.size == (size))
						Count++;
			}
				
			return Count;	
				
		}	
			
			
			
}
