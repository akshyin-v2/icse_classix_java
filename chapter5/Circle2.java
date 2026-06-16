public class Circle2{
	double radius;
	double calculateArea(){
		return 3.14*radius*radius;
	}
	public static void main(String [] args){
		Circle2 c= new Circle2();
		c.radius=5.0;
		double area = c.calculateArea();
		System.out.println("Radius = "+c.radius+" Area = "+area);
	}
}
		
