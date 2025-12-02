import java.util.*;
public class ProductofDigit
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ENter number");
		int num=sc.nextInt();
		int prod=1,rem;
		while(num>0)
		{
			rem=num%10;
			prod=prod*rem;
			num=num/10;
		}
		System.out.println("product is"+prod);
	}
}