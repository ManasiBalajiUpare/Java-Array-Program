import java.util.*;
public class PlaindromeNumber
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ENter number");
		int num=sc.nextInt();
		int rem,rev=0;
		int temp=num;
		while(temp>0)
		{
			rem=temp%10;
			temp=temp/10;
			rev=rev*10+rem;
			
		}
		if(rev==temp)
		{
			System.out.println("palindrome");
		}
		else
		{
			System.out.println("not palindrome");
		}
	}
}