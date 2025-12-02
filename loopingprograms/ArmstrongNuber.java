import java.util.*;
public class ArmstrongNuber
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sc.nextInt();
		int temp=num;
		int p,j;
		int count=0,rem,sum=0;
		while(temp>0)
		{
			temp=temp/10;
			++count;
		}
		num=temp;
		while(num>0)
		{
			rem=num%10;
			num=num/10;
			p=1;
			j=1;
			while( j<=count)
			{
				p=p*rem;
				j++;
			}
			sum=sum+p;
			
		}
		if(sum==temp)
		System.out.println("Armstrong number");
		else
		System.out.println("not armstrong number");
		
		
	}
}