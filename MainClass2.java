package inheritance;

class Dad{
	int cash=20000;
}
class Son extends Dad{
	
}

public class MainClass2 {

	public static void main(String[] args) {
		//create ob
		Dad d1=new Dad();
		Son s1=new Son();
		System.out.println(d1.cash);
		System.out.println(s1.cash); 
	}

}
