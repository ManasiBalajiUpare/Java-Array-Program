import java.util.*;
public class CountEvenNumbers
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array element");
		int size=sc.nextInt();
		System.out.println("Enter array elements");
		int a[]=new int[size];
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		int count=0;
		for(int i=0;i<a.length;i++)
		{
			if(i%2==0)
			{
				count++;
			}
		}
		System.out.println("Count of even number from array is:"+count);
	}
}