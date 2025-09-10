package inheritance;
//single class
class Laptop{
	String name;
	int price;
}
//multiple class
class Bike{
	int price;
	String name;
	
}



public class MainClass {

	public static void main(String[] args) {
		//create object 1
		Laptop l1=new Laptop();
		l1.name="hp";
		System.out.println(l1.name);
		//create object2
		Laptop l2=new Laptop();
		l2.name="lenova";
		System.out.println(l2.name);
		//create ob for bike
		Bike b1=new Bike();
		b1.name="Hero";
		b1.price=18;
		System.out.println(b1.price);
		System.out.println(b1.name);
		
		
	}

}
