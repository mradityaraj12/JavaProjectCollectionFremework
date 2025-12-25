package collection_shirtProject;

public class User {
	public static void main(String[] args) {
		 
		Service service = new Service();
		service.addShirt(new Shirt("Arrow","white" , 2456 , 40  ));
		service.addShirt(new Shirt("Allen","Black" , 3000 , 44  ));
		service.addShirt(new Shirt("VanHu","Red" , 2500 , 40  ));
		service.addShirt(new Shirt("BB","white" , 3800 , 42  ));
		service.addShirt(new Shirt("VanHu","white" , 2000 , 42  ));
		service.addShirt(new Shirt("Allen","Blue" , 4000 , 40  ));
		service.addShirt(new Shirt("Arrow","Black" , 2500 , 42  ));
		service.addShirt(new Shirt("VanHu","Red" , 2500 , 38  ));
		service.addShirt(new Shirt("BB","white" , 50000 , 42  ));
		service.addShirt(new Shirt("VanHu","white" , 2000 , 42  ));
		service.addShirt(new Shirt("BB", "Blue" , 2026 , 40  ));
		service.addShirt(new Shirt("Arrow","Black" , 4500, 42  ));
     
		service.start();

	}

}
