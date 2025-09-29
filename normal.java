package DSA.INHERITANCE;
class vehicle
{
	private String model;
	private int year;
	vehicle(String model, int year)
	{
		this.model=model;
		this.year=year;
	}
	void display1()
	{
		System.out.println("name of the car is:"+model+"\nTHE CAR YEAR IS:"+year);
	}
}
class car extends vehicle
{
	private int car_id;
	private double price;
	car(String model, int year, int car_id, double price)
	{
		super(model,year);
		this.car_id=car_id;
		this.price=price;
	}
	void display2()
	{
		System.out.println("car id is:"+car_id+"\ncar price is:"+price);
		
	}
}
public class normal
{
	public static void main(String[] args)
	{
	car c1= new car("G-WAGON",2025,1111,10000000.500);
	c1.display1();
	c1.display2();
	}

}