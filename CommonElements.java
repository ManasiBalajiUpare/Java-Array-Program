import java.util.*;
public class CommonElements
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ENter the size of first array");
		int size=sc.nextInt();
		System.out.println("ENter element of first array");
		int a[]=new int[size];
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("ENter the size of second array");
		int size1=sc.nextInt();
		System.out.println("ENter the elemenet of second array");
		int a1[]=new int[size1];
		for(int i=0;i<a1.length;i++)
		{
			a1[i]=sc.nextInt();
			
		}
		System.out.println("Common elements from array");
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a1.length;j++)
			{
				if(a[i]==a1[j])
				{
					System.out.println(a[i]+"");
				}
			}
		}
	}
	
}