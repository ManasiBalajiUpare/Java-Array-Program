import java.util.*;
public class CountNumberOfDigit
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ENter your number");
		int num=sc.nextInt();
		int count=0;
		int temp=num;
	while(temp!=0)
		{	temp=temp/10;
			count++;
			}
			System.out.println("number of digit in "+num+"\nis\n"+ count);
	}
}