import java.util.*;
public class PerfectNumber
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sc.nextInt();
		int sum=0;
		for(int i=1;i<=num/2;i++)
		{
			if(num%2==0)
			{
				sum=sum+i;
			}
		}
		if(sum==num)
		{
			System.out.println("perfect number");
			
		}
		else
		{
			System.out.println("not perfect number");
		}
	}
}