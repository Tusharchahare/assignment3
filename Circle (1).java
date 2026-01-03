import java.util.Scanner;
public class Circle{
	public static void main(String[] args){
	float r;
	int n;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Radius:");
	r=sc.nextFloat();
	do{

		System.out.println("Menu:");
		System.out.println("1:Area of Circle");
		System.out.println("2:Circumference of Circle");
		System.out.println("3:Volume of sphere ");
		
		System.out.println("Enter Choice : ");
		n=sc.nextInt();
		
		switch(n){
		
		case 1 :double area=Math.PI * r * r;
			System.out.println("Area of circle with given radius is: " + area);
			break;

		case 2 :double circum=2 * Math.PI * r;
			System.out.println("Circumference of circle with given radius is: " + circum);
			break;

		case 3 :double volume=(4.0 / 3) * Math.PI * r * r * r;
			System.out.println("Volume of sphere is : " + volume);
			break;
			
			}
		
		}
		while(n!=0);
	}
} 
			
			







			

		

