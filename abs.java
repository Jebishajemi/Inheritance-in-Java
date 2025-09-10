package inheritance;

abstract class shape
{
	double dim1,dim2;
	shape(double d1,double d2)
	{
		dim1=d1;
		dim2=d2;
	}
	abstract double Area();
}
class Rec extends shape{
	Rec(double l,double b)
	{
		super(l,b);
	}

	double Area()
	{
		return dim1*dim2;
	}
}
public class abs {
	public static void main(String[]args) {
		Rec ob=new Rec(2,3);
		System.out.println(ob.Area());
		
	}

}
