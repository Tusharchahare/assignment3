import java.util.Scanner;
public class Operations1{
	public static void main(String[] args){
	int x,y,n;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter first Number:");
	x=sc.nextInt();
	System.out.println("Enter second Number:");
	y=sc.nextInt();
	
	do{

		System.out.println("Options:");
		System.out.println("1:Equality check");
		System.out.println("2:Less than Check");
		System.out.println("3:Quetiont and Remainder");
		System.out.println("4:Range");
		System.out.println("5:Swap");
		
		System.out.println("Enter Choice : ");
		n=sc.nextInt();
		
		switch(n){
		
		case 1 :if(x==y)
			System.out.println("Numbers are Equal!");
			else
			System.out.println("Numbers Are Not Equal !");
			break;
		case 2 :if(x<y)
			System.out.println("First number is less than Second !");
			else 
			System.out.println("First number is Greater than Second !");
			break;
		case 3 :int a=x/y;
			System.out.println("Quetiont is : "  + a);
			int b=x%y;
			System.out.println("Remainder is : " + b);
			break;
		case 4 :System.out.println("Enter A Number:");
			int z=sc.nextInt();
			if(z>x && z<y || z<x && z>y)
			System.out.println("Number is Within the Range !");
			else
			System.out.println("Number is not in the above range !");
			break;
		case 5 :int temp=x;
			x=y;
			y=temp;
			System.out.println("Numbers After Swapping : " + x + " " + y);
			break;
			}
		
		}
		while(n!=0);
	}
} 
			
			







			

		

