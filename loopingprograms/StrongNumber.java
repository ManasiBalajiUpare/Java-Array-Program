import java.util.*;
public class StrongNumber
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sc.nextInt();
		int temp,sum=0;
		temp=num;
		while(temp>0)
		{
			int rem=temp%10;
			int fact=1;
			for(int i=1;i<=rem;i++)
			{
				fact=fact*i;
			}
			sum=sum+fact;
			temp=temp/10;
		}
		if(sum==num)
		{
			System.out.println("Strong number");
		}
		else
		{
			System.out.println("not Strong number");
		}
	}
}