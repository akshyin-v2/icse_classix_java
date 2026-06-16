public class Circle{
	double radius;
	double area;
	double calculateArea(){
		return 3.14*radius*radius;
	}
	public static void main(String [] args){
		Circle c= new Circle();
		c.radius=5.0;
		c.area = c.calculateArea();
		System.out.println("R = "+c.radius+" A = "+c.area);
	}
}
		
