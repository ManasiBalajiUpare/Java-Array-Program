import java.util.*;
public class PowerApp
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter base and index");
		int base=sc.nextInt();
		int index=sc.nextInt();
		int result=1;
		for(int i=1;i<=index;i++)
		{
			result=result*base;
		}
		System.out.println("power is"+result);
	}
}