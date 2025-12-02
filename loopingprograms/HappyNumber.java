import java.util.*;
public class HappyNumber
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your number");
		int num=sc.nextInt();
		int temp=num;
		int sum=0,rem;
		while(temp!=1&& temp!=4)
		{	sum=0;
			while(temp>0)
			{	rem=temp%10;
				sum=sum+(rem*rem);
				temp=temp/10;
				
			}
			temp=sum;
	
		}
		if(temp==1)
		{	System.out.println("number"+num+"is happy number");
		}
		else
		{
			System.out.println("number"+num+"is not happy number");
		}
	}
}