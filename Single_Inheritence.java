package inheritance;
//superClass
class Animal{
	//call function
	void eat()
	{
		System.out.println("This animal can eat");
	}
}
//create derived class
class dog extends Animal{
     void bark()
     {
    	 System.out.println("Barks");
     }
}



public class Single_Inheritence {

	public static void main(String[] args) {
		// TODO Auto-generated method 
         //create ob
		dog d1=new dog();
		d1.bark();
		d1.eat();
		
		

	}

}
