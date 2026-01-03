import java.util.Scanner;
public class MathOper{
	public static void main(String[] args){
		int a,b;
		char ch;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter First Number:");
		a=sc.nextInt();
		System.out.println("Enter Second Number:");
		b=sc.nextInt();
	
		System.out.println("Enter the operation you want to perform !");
		ch=sc.next().charAt(0);
	
		switch(ch){
	
		case '+' : System.out.println(a+b);
		         break;
	
		case '-' : System.out.println(a-b);
			 break;
	
	        case '*' : System.out.println(a*b);
			 break;
	
		case '/' : System.out.println(a/b);
			 break;
		}
	}
}