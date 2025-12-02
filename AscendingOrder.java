import java.util.*;
public class AscendingOrder
{
	public static void main(String x[])
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("ENter the size  of array");
		int size=sc.nextInt();
		System.out.println("Enter array elements");
		int a[]=new int[size];
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]>a[j])
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		System.out.println("After ascending sorted array");
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]+"");
		}
	}
}