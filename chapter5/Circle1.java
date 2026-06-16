public class Circle1{
	double radius;
	double area;
	void calculateArea(){
		 area=3.14*radius*radius;
	}
	public static void main(String [] args){
		Circle1 c= new Circle1();
		c.radius=5.0;
		c.calculateArea();
		System.out.println("R = "+c.radius+" A = "+c.area);
	}
}
		
