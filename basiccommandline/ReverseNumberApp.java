import java.util.*;
public class ReverseNumberApp
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ENter number");
		int num=sc.nextInt();
		int rem,rev=0;
		while(num>0)
		{
			rem=num%10;
			num=num/10;
			rev=rev*10+rem;
		}
		System.out.println("reverse number is"+rev);
	}
}